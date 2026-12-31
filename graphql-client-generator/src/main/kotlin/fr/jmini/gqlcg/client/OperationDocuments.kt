package fr.jmini.gqlcg.client

import fr.jmini.genovify.core.INDENT
import fr.jmini.genovify.core.indented
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.Type
import fr.jmini.gqlcg.query.SelectedField
import fr.jmini.gqlcg.query.SelectedOperations
import fr.jmini.gqlcg.query.SelectedType
import fr.jmini.gqlcg.schema.internal.isLeaf

/** An operation as text, for the clients which send a GraphQL document. */
internal class OperationDocument(
    val name: String,
    val responseField: String,
    val description: String?,
    val variables: List<Variable>,
    val text: String,
) {
    class Variable(
        val name: String,
        val value: SelectedValue,
    )
}

internal class OperationDocuments(
    schema: Schema,
) {
    private val selections = Selections(schema)

    fun of(selected: SelectedOperations): List<OperationDocument> {
        val documents =
            listOfNotNull(selected.query?.let { it to "query" }, selected.mutation?.let { it to "mutation" }).flatMap { (root, keyword) ->
                root.fields.map { document(selections.type(root.typeName), it, keyword) }
            }
        check(documents.isNotEmpty()) { "Nothing is selected" }
        requireUnique(documents.map { it.name }, "operations")
        return documents
    }

    private fun document(
        root: Type,
        selected: SelectedField,
        keyword: String,
    ): OperationDocument {
        val name = selected.responseName()
        val writer = Writer()
        val body = writer.field(root, selected, name, isOperation = true)
        val variables = writer.variables.values.toList()
        val declarations = if (variables.isEmpty()) "" else variables.joinToString(prefix = "(", postfix = ")") { "$${it.name}: ${it.value.graphQlType()}" }
        return OperationDocument(name, name, selections.field(root, selected.name).description, variables, "$keyword $name$declarations {\n${body.indented(INDENT)}\n}\n")
    }

    private inner class Writer {
        val variables = linkedMapOf<String, OperationDocument.Variable>()
        private val paths = mutableMapOf<String, String>()

        fun field(
            type: Type,
            selected: SelectedField,
            path: String,
            isOperation: Boolean = false,
        ): String {
            val field = selections.field(type, selected.name)
            val args =
                selections.args(field, selected, path).map { value ->
                    val name = value.parameterName(if (isOperation) null else selected)
                    // Two types of a union can have the same field with the same argument
                    val other = paths.putIfAbsent(name, path)
                    check(other == null || (other == path && variables.getValue(name).value.graphQlType() == value.graphQlType())) {
                        "The arguments of '$other' and '$path' have the same name '$name'. Give another name with \$_hints(h -> h.parameterName(..))"
                    }
                    variables.putIfAbsent(name, OperationDocument.Variable(name, value))
                    "${value.arg.name}: $$name"
                }
            val alias = if (selected.responseName() == selected.name) "" else "${selected.responseName()}: "
            val text = alias + selected.name + if (args.isEmpty()) "" else args.joinToString(prefix = "(", postfix = ")")
            val nested = selected.type
            check(field.type.isLeaf == (nested == null)) { if (nested == null) "Select at least one field in '$path'" else "'$path' has no field" }
            return if (nested == null) text else "$text ${selection(nested, path)}"
        }

        private fun selection(
            selected: SelectedType,
            path: String,
        ): String {
            check(selected.fields.isNotEmpty() || selected.possibleTypes.isNotEmpty()) { "Select at least one field in '$path'" }
            val type = selections.type(selected.typeName)
            val lines =
                (if (selected.possibleTypes.isEmpty()) emptyList() else listOf("__typename")) +
                    selected.fields.map { field(type, it, "$path.${it.responseName()}") } +
                    selected.possibleTypes.map { "... on ${it.typeName} ${selection(it, path)}" }
            return "{\n${lines.joinToString("\n").indented(INDENT)}\n}"
        }
    }
}

/** `superheroesWithPowers` to `SUPERHEROES_WITH_POWERS` */
internal fun constantName(name: String) = name.replace(Regex("([a-z0-9])([A-Z])"), "$1_$2").uppercase()
