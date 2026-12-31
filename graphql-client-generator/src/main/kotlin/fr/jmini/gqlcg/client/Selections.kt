package fr.jmini.gqlcg.client

import fr.jmini.gql.schema.SchemaUtil
import fr.jmini.gql.schema.model.Field
import fr.jmini.gql.schema.model.InputValue
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.Type
import fr.jmini.gqlcg.query.SelectedArg
import fr.jmini.gqlcg.query.SelectedField
import fr.jmini.gqlcg.schema.internal.capitalized
import fr.jmini.gqlcg.schema.internal.isRequired
import fr.jmini.gqlcg.schema.internal.toGraphQl

/** An argument which is a parameter of the operation. */
internal class SelectedValue(
    val arg: InputValue,
    private val selected: SelectedArg?,
) {
    val isNonNull get() = arg.type.kind == Kind.NON_NULL || selected?.nonNull == true
    val inputType get() = selected?.type
    val description get() = selected?.description

    fun parameterName(field: SelectedField?) = selected?.parameterName ?: if (field == null) arg.name else field.responseName() + arg.name.capitalized()

    /** As in a GraphQL document: `[ID!]!` */
    fun graphQlType() = arg.type.toGraphQl().let { if (isNonNull && !it.endsWith("!")) "$it!" else it }
}

/** Finds in the schema what is selected. */
internal class Selections(
    val schema: Schema,
) {
    fun type(name: String): Type = SchemaUtil.getTypeByName(schema, name)

    fun field(
        type: Type,
        name: String,
    ): Field = SchemaUtil.getFieldByName(schema, type, name)

    /** The selected arguments and the required ones. */
    fun args(
        field: Field,
        selected: SelectedField,
        path: String,
    ): List<SelectedValue> {
        val byName = selected.args.associateBy { it.name }
        val unknown =
            byName.keys -
                field.args
                    .orEmpty()
                    .map { it.name }
                    .toSet()
        check(unknown.isEmpty()) { "'$path' has no argument $unknown" }
        return field.args
            .orEmpty()
            .filter { it.isRequired || it.name in byName }
            .map { SelectedValue(it, byName[it.name]) }
    }
}

internal fun requireUnique(
    names: List<String>,
    what: String,
) {
    val twice =
        names
            .groupingBy { it }
            .eachCount()
            .filterValues { it > 1 }
            .keys
    check(twice.isEmpty()) { "The $what have the same name: $twice. Give another name with \$_hints(..)" }
}
