package fr.jmini.gqlcg.client

import fr.jmini.gql.schema.model.Schema
import fr.jmini.gqlcg.query.SelectedField
import fr.jmini.gqlcg.query.SelectedInput
import fr.jmini.gqlcg.query.SelectedOperations
import fr.jmini.gqlcg.query.SelectedType

/** The fields of a class, without their order: the same shape gives the same class. */
internal data class Shape(
    val typeName: String,
    val className: String?,
    val fields: Set<Any>,
    val possibleTypes: Set<Shape>,
)

private data class FieldShape(
    val name: String,
    val graphQlName: String,
    val scalar: String?,
    val type: Shape?,
)

internal fun shape(
    typeName: String,
    className: String?,
    fields: List<SelectedField>,
    possibleTypes: List<SelectedType> = emptyList(),
): Shape =
    Shape(
        typeName,
        className,
        fields.map { field -> FieldShape(field.responseName(), field.name, field.scalar, field.type?.let { shape(it.typeName, it.className, it.fields, it.possibleTypes) }) }.toSet(),
        possibleTypes.map { shape(it.typeName, it.className, it.fields) }.toSet(),
    )

/**
 * Names of the classes without a hint: the one of the type, then with a number. If a shared interface has the name of the type,
 * the first class has the number 1.
 */
internal class ClassNames(
    schema: Schema,
    selected: SelectedOperations,
) {
    private val typeNames = schema.types.map { it.name }.toSet()
    private val hints = mutableSetOf<String>()
    private val names = mutableMapOf<Any, String>()

    /** Shared interfaces which are generated. */
    val interfaces = sortedSetOf<String>()
    val interfaceDescriptions = mutableMapOf<String, String>()

    init {
        listOfNotNull(selected.query, selected.mutation).forEach { root -> root.fields.forEach(::collect) }
        val both = hints intersect interfaces
        check(both.isEmpty()) { "The names $both are used for a class and for an interface" }
    }

    /** @param shape what the class contains */
    fun of(
        typeName: String,
        shape: Any,
    ): String =
        names.getOrPut(shape) {
            val first = if (typeName in interfaces) emptySequence() else sequenceOf(typeName)
            val numbered = generateSequence(if (typeName in interfaces) 1 else 2) { it + 1 }.map { "$typeName$it" }.filter { it !in typeNames }
            (first + numbered).first { it !in hints && it !in interfaces && it !in names.values }
        }

    private fun collect(field: SelectedField) {
        field.args.forEach { it.type?.let(::collect) }
        field.type?.let(::collect)
    }

    private fun collect(type: SelectedType) {
        collect(type.className, type.interfaceNames, type.interfaceDescriptions)
        type.fields.forEach(::collect)
        type.possibleTypes.forEach(::collect)
    }

    private fun collect(input: SelectedInput) {
        collect(input.className, input.interfaceNames, input.interfaceDescriptions)
        input.fields.forEach { it.types.forEach(::collect) }
    }

    private fun collect(
        className: String?,
        interfaceNames: Set<String>,
        descriptions: Map<String, String>,
    ) {
        className?.let(hints::add)
        interfaces += interfaceNames.filter { it.isGenerated() }
        descriptions.forEach { (name, description) ->
            check(name.isGenerated()) { "The interface '$name' is not generated, it can not have a description" }
            interfaceDescriptions.merge("interface '$name'", name, description)
        }
    }
}

/** A qualified name is an existing interface. */
internal fun String.isGenerated() = '.' !in this

/** The description can be given only once, but not two different ones. */
internal fun MutableMap<String, String>.merge(
    what: String,
    key: String,
    description: String,
) {
    val other = putIfAbsent(key, description)
    check(other == null || other == description) { "The $what has two descriptions: '$other' and '$description'" }
}
