package fr.jmini.gqlcg.client

import fr.jmini.genovify.core.INDENT
import fr.jmini.genovify.core.indented
import fr.jmini.gql.schema.model.InputValue
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.TypeRef
import fr.jmini.gqlcg.query.SelectedInput
import fr.jmini.gqlcg.schema.internal.isRequired
import fr.jmini.gqlcg.schema.internal.named
import fr.jmini.gqlcg.schema.internal.toGraphQl

/**
 * The variables of an operation as JSON, to fill in: the value is the type, `"<ID!>"`.
 *
 * Not `null` for what is optional: in a mutation it can remove a value. The server refuses most of the types which were not replaced.
 */
internal class OperationVariables(
    private val selections: Selections,
) {
    fun json(variables: List<OperationDocument.Variable>): String = members(variables.map { it.name to variable(it.value) }) + "\n"

    private fun variable(value: SelectedValue): String {
        val type = value.arg.type
        val input = value.inputType ?: if (isObject(type)) allFields(type) else null
        return value(type, value.graphQlType() + default(value.arg), listOfNotNull(input), emptySet())
    }

    /**
     * @param text the type, as it is shown
     * @param inputs the fields of the object, empty to show only its type. A list has one item for each of them
     * @param parents the types around this value: an input type can contain itself
     */
    private fun value(
        type: TypeRef,
        text: String,
        inputs: List<SelectedInput>,
        parents: Set<String>,
    ): String =
        when (type.kind) {
            Kind.NON_NULL -> {
                value(type.ofType, text, inputs, parents)
            }

            Kind.LIST -> {
                val items = if (inputs.isEmpty()) listOf(inputs) else inputs.map { listOf(it) }
                items.joinToString(",\n", "[\n", "\n]") { value(type.ofType, type.ofType.toGraphQl(), it, parents).indented(INDENT) }
            }

            else -> {
                if (inputs.isEmpty()) string("<$text>") else fields(inputs.first(), parents)
            }
        }

    /** The selected fields and the required ones, or all of them. */
    private fun fields(
        input: SelectedInput,
        parents: Set<String>,
    ): String {
        val selected = input.fields.associateBy { it.name }
        val path = parents + input.typeName
        val fields = selections.type(input.typeName).inputFields.filter { selected.isEmpty() || it.name in selected || it.isRequired }
        return members(
            fields.map { field ->
                val name = field.type.named().name
                val isExpanded = field.isRequired && name !in path && isObject(field.type)
                val inputs = selected[field.name]?.types.orEmpty().ifEmpty { if (isExpanded) listOf(allFields(field.type)) else emptyList() }
                val text = selected[field.name]?.scalar?.let { field.type.toGraphQl().replace(name, it) } ?: field.type.toGraphQl()
                field.name to value(field.type, text + default(field), inputs, path)
            },
        )
    }

    private fun isObject(type: TypeRef) = type.named().kind == Kind.INPUT_OBJECT

    private fun allFields(type: TypeRef) = SelectedInput(type.named().name, null, emptySet(), emptyList(), null, emptyMap())

    private fun default(value: InputValue) = value.defaultValue?.let { " = $it" }.orEmpty()

    private fun members(values: List<Pair<String, String>>) = values.joinToString(",\n", "{\n", "\n}") { (name, value) -> "${string(name)}: $value".indented(INDENT) }

    private fun string(text: String) =
        text
            .map {
                when {
                    it == '"' || it == '\\' -> "\\$it"
                    it.isISOControl() -> "\\u%04x".format(it.code)
                    else -> "$it"
                }
            }.joinToString("", "\"", "\"")
}
