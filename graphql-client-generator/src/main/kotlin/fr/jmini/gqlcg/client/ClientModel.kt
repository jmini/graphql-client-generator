package fr.jmini.gqlcg.client

import fr.jmini.gql.schema.model.Field
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.Type
import fr.jmini.gql.schema.model.TypeRef
import fr.jmini.gqlcg.query.SelectedField
import fr.jmini.gqlcg.query.SelectedInput
import fr.jmini.gqlcg.query.SelectedOperations
import fr.jmini.gqlcg.query.SelectedType
import fr.jmini.gqlcg.schema.internal.isLeaf
import fr.jmini.gqlcg.schema.internal.isRequired
import fr.jmini.gqlcg.schema.internal.named
import fr.jmini.gqlcg.schema.internal.toJavaName

internal class Operation(
    val name: String,
    val isMutation: Boolean,
    val field: Field,
    val className: String?,
    val scalar: String?,
    val parameters: List<Parameter>,
    val description: String?,
)

/**
 * @property className of an input type
 * @property path of the field which has the argument, `null` for an argument of the operation
 */
internal class Parameter(
    val name: String,
    val value: SelectedValue,
    val className: String?,
    val path: String?,
)

/**
 * @property className of the value, `null` for a scalar or an enum
 * @property scalar if it is not the one of the schema
 */
internal data class Property(
    val name: String,
    val graphQlName: String,
    val responseName: String,
    val className: String? = null,
    val scalar: String? = null,
    val isNullable: Boolean = false,
)

/**
 * @property possibleTypes class names by type name, if the class is a Java interface
 * @property description of the class, instead of the one of the schema
 * @property descriptions of the properties, by name. They are not a part of the content: the class of two selections has the descriptions of both
 * @property others the possible types without their own selection. The client fails if it does not know the type of a value
 */
internal class ModelClass(
    val name: String,
    val type: Type,
    val properties: Set<Property>,
    val path: String,
    val possibleTypes: Map<String, String>? = null,
    val others: List<ModelClass> = emptyList(),
    description: String? = null,
    val descriptions: MutableMap<String, String> = mutableMapOf(),
) {
    var description = description
        private set

    /** Simple names of generated interfaces, or qualified names. */
    val interfaces = sortedSetOf<String>()
    val isInput get() = type.kind == Kind.INPUT_OBJECT
    val content get() = Triple(type.name, properties, possibleTypes)

    fun describeAs(other: ModelClass) {
        check(description == null || other.description == null || description == other.description) {
            "The class '$name' has two descriptions: '$description' and '${other.description}'. Give one of them another name with \$_hints(h -> h.className(..))"
        }
        description = description ?: other.description
        other.descriptions.forEach { (property, text) -> descriptions.merge("field '$property' of the class '$name'", property, text) }
        others.forEach { nested -> other.others.find { it.name == nested.name }?.let(nested::describeAs) }
    }

    fun content() = (properties.map { it.name + (it.className?.let { name -> ":$name" } ?: "") } + possibleTypes.orEmpty().keys.map { "... on $it" }).joinToString(prefix = "[", postfix = "]")
}

/**
 * The classes and the operations of a client.
 *
 * Two selections with the same content give one class. A class contains only smaller selections, it can not contain itself:
 * the type-safe client of SmallRye refuses a recursion.
 */
internal class ClientModel(
    schema: Schema,
    selected: SelectedOperations,
) {
    private val selections = Selections(schema)
    private val names = ClassNames(schema, selected)

    val classes = sortedMapOf<String, ModelClass>()

    /** Enums and custom scalars, by name. */
    val leaves = sortedMapOf<String, Type>()

    val operations =
        listOfNotNull(selected.query?.let { it to false }, selected.mutation?.let { it to true }).flatMap { (root, isMutation) ->
            root.fields.map { operation(selections.type(root.typeName), it, isMutation) }
        }

    val interfaceDescriptions: Map<String, String> = names.interfaceDescriptions

    /** The classes of each shared interface. */
    val sharedInterfaces: Map<String, List<ModelClass>> = names.interfaces.associateWith { name -> classes.values.filter { name in it.interfaces } }

    init {
        check(operations.isNotEmpty()) { "Nothing is selected" }
        requireUnique(operations.map { it.name }, "operations")
        val sameName = (classes.keys + sharedInterfaces.keys) intersect leaves.keys
        check(sameName.isEmpty()) { "Classes with the name of another type of the schema: $sameName" }
    }

    private fun operation(
        root: Type,
        selected: SelectedField,
        isMutation: Boolean,
    ): Operation {
        val name = selected.responseName()
        val field = selections.field(root, selected.name)
        val parameters = selections.args(field, selected, name).map { Parameter(it.parameterName(null), it, use(it, name), null) }
        val nested = Nested()
        val className = nested.select(field, selected, name, "")
        val all = parameters + nested.parameters
        requireUnique(all.map { it.name }, "parameters of the operation '$name'")
        return Operation(name, isMutation, field, className, selected.scalar, all, selected.description)
    }

    /** What is below an operation. */
    private inner class Nested {
        private val args = linkedMapOf<String, List<Parameter>>()
        val parameters get() = args.values.flatten()

        fun select(
            field: Field,
            selected: SelectedField,
            path: String,
            javaPath: String,
        ): String? {
            if (field.type.isLeaf) {
                check(selected.type == null) { "'$path' has no field" }
                use(field.type, selected.scalar, path)
                return null
            }
            check(selected.scalar == null) { "'$path' is not a scalar" }
            val selectedType = checkNotNull(selected.type) { "Select at least one field in '$path'" }
            check(selectedType.typeName == field.type.named().name) { "'$path' is a ${field.type.named().name}, not a ${selectedType.typeName}" }
            return select(selectedType, path, javaPath)
        }

        private fun select(
            selected: SelectedType,
            path: String,
            javaPath: String,
        ): String {
            val type = selections.type(selected.typeName)
            val name = selected.className ?: names.of(type.name, shape(type.name, null, selected.fields, selected.possibleTypes))
            if (selected.possibleTypes.isEmpty()) {
                check(type.kind != Kind.UNION) { "Select at least one type in '$path': ${type.possibleTypes.map { it.name }}" }
                add(
                    ModelClass(name, type, properties(type, selected.fields, path, javaPath), path, description = selected.classDescription, descriptions = descriptions(selected.fields)),
                    selected.interfaceNames,
                )
                return name
            }
            val byName = selected.possibleTypes.associateBy { it.typeName }
            val possibleTypes =
                type.possibleTypes.map { selections.type(it.name) }.map { possible ->
                    val selection = byName[possible.name]
                    val fields = (selected.fields + selection?.fields.orEmpty()).distinct()
                    requireUnique(fields.map { it.responseName() }, "fields of '$path' for ${possible.name}")
                    val className = if (selection == null) possible.name else selection.className ?: names.of(possible.name, shape(possible.name, null, fields))
                    ModelClass(className, possible, properties(possible, fields, path, javaPath).ifEmpty { setOf(TYPENAME) }, "$path(${possible.name})", description = selection?.classDescription, descriptions = descriptions(fields))
                }
            val unknown = byName.keys - possibleTypes.map { it.type.name }.toSet()
            check(unknown.isEmpty()) { "$unknown is not possible in '$path'" }
            val common = if (selected.fields.isEmpty()) emptySet() else properties(type, selected.fields, path, javaPath)
            val (explicit, others) = possibleTypes.partition { it.type.name in byName }
            add(ModelClass(name, type, common, path, explicit.associate { it.type.name to it.name }, others, selected.classDescription, descriptions(selected.fields)), selected.interfaceNames)
            explicit.forEach { add(it, byName.getValue(it.type.name).interfaceNames + name) }
            return name
        }

        private fun properties(
            type: Type,
            fields: List<SelectedField>,
            path: String,
            javaPath: String,
        ): Set<Property> {
            check(fields.isNotEmpty() || type.kind == Kind.OBJECT) { "Select at least one field in '$path'" }
            return fields
                .map { selected ->
                    val field = selections.field(type, selected.name)
                    val name = toJavaName(selected.responseName())
                    val fieldPath = "$path.${selected.responseName()}"
                    val nestedPath = if (javaPath.isEmpty()) name else "$javaPath.$name"
                    addParameters(field, selected, fieldPath, nestedPath)
                    Property(name, selected.name, selected.responseName(), select(field, selected, fieldPath, nestedPath), selected.scalar)
                }.toSet()
        }

        private fun descriptions(fields: List<SelectedField>) =
            mutableMapOf<String, String>().apply {
                fields.forEach { field -> field.description?.let { put(toJavaName(field.responseName()), it) } }
            }

        private fun addParameters(
            field: Field,
            selected: SelectedField,
            path: String,
            javaPath: String,
        ) {
            val added = selections.args(field, selected, path).map { Parameter(it.parameterName(selected), it, use(it, path), javaPath) }
            val others = args.putIfAbsent(javaPath, added) ?: return
            // The path does not contain the type: the arguments are sent for all the types which have this field
            check(others.map { it.name to it.value.arg.name } == added.map { it.name to it.value.arg.name }) {
                "The field '$path' has different arguments in several types, give it another name with \$_hints(h -> h.alias(..))"
            }
        }
    }

    /** Returns whether the class is new. */
    private fun add(
        added: ModelClass,
        interfaces: Set<String>,
    ): Boolean {
        check(added.properties.isNotEmpty() || added.possibleTypes != null) { "Select at least one field in '${added.path}'" }
        val other = classes.putIfAbsent(added.name, added)
        check(other == null || other.content == added.content) {
            "The class '${added.name}' would have different fields: ${other?.content()} for '${other?.path}' and ${added.content()} for '${added.path}'. " +
                "Give one of them another name with \$_hints(h -> h.className(..))"
        }
        classes.getValue(added.name).interfaces += interfaces
        other?.describeAs(added)
        return other == null
    }

    /** Returns the name of the class of an input type. */
    private fun use(
        value: SelectedValue,
        path: String,
    ): String? = useInput(value.arg.type, value.inputType, null, "$path(${value.arg.name})")

    private fun useInput(
        ref: TypeRef,
        selected: SelectedInput?,
        scalar: String?,
        path: String,
    ): String? {
        if (ref.isLeaf) {
            check(selected == null) { "'$path' has no field" }
            use(ref, scalar, path)
            return null
        }
        check(scalar == null) { "'$path' is not a scalar" }
        val type = selections.type(ref.named().name)
        check(selected == null || selected.typeName == type.name) { "'$path' is a ${type.name}, not a ${selected?.typeName}" }
        val fields = inputFields(type, selected, path)
        val properties =
            fields.map { (field, selectedField) ->
                val className = if (field.type.isLeaf) null else fieldClassName(field.type, selectedField?.types.orEmpty(), "$path.${field.name}")
                Property(toJavaName(field.name), field.name, field.name, className, selectedField?.scalar, selectedField?.nullable == true)
            }
        val name = inputName(type, selected, path)
        val descriptions = mutableMapOf<String, String>()
        fields.forEach { (field, selectedField) -> selectedField?.description?.let { descriptions[toJavaName(field.name)] = it } }
        // An input type can contain itself
        if (add(ModelClass(name, type, properties.toSet(), path, description = selected?.classDescription, descriptions = descriptions), selected?.interfaceNames.orEmpty()) || selected != null) {
            fields.forEach { (field, selectedField) ->
                selectedField
                    ?.types
                    .orEmpty()
                    .ifEmpty { listOf(null) }
                    .forEach { useInput(field.type, it, selectedField?.scalar, "$path.${field.name}") }
            }
        }
        return name
    }

    /** The class of the value, or the interface if it has one of several classes. */
    private fun fieldClassName(
        ref: TypeRef,
        selected: List<SelectedInput>,
        path: String,
    ): String {
        if (selected.size < 2) return inputName(selections.type(ref.named().name), selected.singleOrNull(), path)
        val common = selected.map { it.interfaceNames }.reduce(Set<String>::intersect).filter { it.isGenerated() }
        return checkNotNull(common.singleOrNull()) { "'$path' is selected ${selected.size} times: give all of them one common interface with \$_hints(h -> h.interfaceName(..))" }
    }

    private fun inputName(
        type: Type,
        selected: SelectedInput?,
        path: String,
    ) = selected?.className ?: names.of(type.name, inputShape(type, selected, path))

    /** The name of the type if the class has all the fields, without any hint. */
    private fun inputShape(
        type: Type,
        selected: SelectedInput?,
        path: String,
    ): Any {
        val fields = inputFields(type, selected, path)
        val plain = fields.size == type.inputFields.size && fields.all { (_, field) -> field == null || (!field.nullable && field.scalar == null && field.types.isEmpty()) }
        if (plain) return type.name
        return type.name to
            fields
                .map { (field, selectedField) ->
                    val nested = if (field.type.isLeaf) null else selections.type(field.type.named().name)
                    val types =
                        nested?.let { type ->
                            selectedField
                                ?.types
                                .orEmpty()
                                .ifEmpty { listOf(null) }
                                .map { it?.className ?: inputShape(type, it, path) }
                        }
                    listOf(field.name, selectedField?.nullable == true, selectedField?.scalar, types)
                }.toSet()
    }

    /** The selected fields and the required ones, or all of them. */
    private fun inputFields(
        type: Type,
        selected: SelectedInput?,
        path: String,
    ) = selected?.fields.orEmpty().associateBy { it.name }.let { byName ->
        val unknown = byName.keys - type.inputFields.map { it.name }.toSet()
        check(unknown.isEmpty()) { "'$path' has no field $unknown" }
        type.inputFields.filter { byName.isEmpty() || it.isRequired || it.name in byName }.map { it to byName[it.name] }
    }

    private fun use(
        ref: TypeRef,
        scalar: String?,
        path: String,
    ) {
        val name = scalar ?: ref.named().name
        if (name in STANDARD_SCALARS || name in leaves) return
        val type = selections.type(name)
        check(scalar == null || type.kind == Kind.SCALAR) { "'$scalar' is not a scalar, in the hint of '$path'" }
        leaves[name] = type
    }

    companion object {
        val STANDARD_SCALARS = setOf("Int", "Float", "String", "Boolean", "ID")
        val TYPENAME = Property("typename", "__typename", "__typename")
    }
}
