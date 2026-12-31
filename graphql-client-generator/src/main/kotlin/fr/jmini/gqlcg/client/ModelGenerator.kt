package fr.jmini.gqlcg.client

import fr.jmini.genovify.core.GeneratedChanges
import fr.jmini.genovify.core.GeneratedFolders
import fr.jmini.genovify.core.SourceFile
import fr.jmini.genovify.java.ClassCreator
import fr.jmini.genovify.java.Documented
import fr.jmini.genovify.java.InterfaceCreator
import fr.jmini.genovify.java.PUBLIC
import fr.jmini.genovify.java.STATIC
import fr.jmini.genovify.java.beans.equalsAndHashCode
import fr.jmini.genovify.java.beans.toStringOf
import fr.jmini.genovify.java.javaClass
import fr.jmini.genovify.java.javaEnum
import fr.jmini.genovify.java.javaInterface
import fr.jmini.gql.schema.SchemaUtil
import fr.jmini.gql.schema.model.Descriptable
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.Type
import fr.jmini.gql.schema.model.TypeRef
import fr.jmini.gqlcg.schema.internal.capitalized
import fr.jmini.gqlcg.schema.internal.describe
import fr.jmini.gqlcg.schema.internal.toJavaName
import fr.jmini.gqlcg.schema.internal.toJavadoc
import java.nio.file.Path
import java.util.function.Predicate

internal const val STRING = "java.lang.String"

/** The Java classes of the standard scalars. */
internal val SCALARS = mapOf("Int" to "java.lang.Integer", "Float" to "java.lang.Double", "String" to STRING, "ID" to STRING, "Boolean" to "java.lang.Boolean")

/** The classes of the responses and of the inputs. They are the same for all the clients, except the annotations. */
internal class ModelGenerator(
    private val schema: Schema,
    private val modelPackage: String,
    private val scalars: Map<String, String>,
    private val isDeprecation: Predicate<String>,
    private val annotations: ModelAnnotations,
) {
    fun generate(model: ClientModel): List<SourceFile> =
        model.classes.values.map { modelClass(it, model) } +
            model.sharedInterfaces.map { (name, classes) -> sharedInterface(name, classes, model) } +
            model.leaves.values
                .filter { it.name !in scalars }
                .map { if (it.kind == Kind.ENUM) enum(it) else customScalar(it) }

    private fun modelClass(
        selected: ModelClass,
        model: ClientModel,
    ): SourceFile =
        if (selected.possibleTypes == null) {
            javaClass(modelPackage, selected.name) { selectedFields(selected, selected.interfaces, selected.interfaces.any { model.classes[it]?.possibleTypes != null }) }
        } else {
            javaInterface(modelPackage, selected.name) {
                describe(selected.type, isDeprecation, selected.description)
                extends_(*selected.interfaces.map(::interfaceType).toTypedArray())
                val classNames = selected.possibleTypes + selected.others.associate { it.type.name to "${selected.name}.${it.name}" }
                annotations.onInterface(this, selected, classNames.toSortedMap().mapValues { modelType(it.value) })
                selected.beanProperties().forEach { getter(it) }
                selected.others.forEach { class_(it.name) { selectedFields(it, setOf(selected.name), true) } }
            }
        }

    private fun ClassCreator.selectedFields(
        selected: ModelClass,
        interfaces: Set<String>,
        isPossibleType: Boolean,
    ) {
        describe(selected.type, isDeprecation, selected.description)
        annotations.onClass(this, selected, isPossibleType)
        implements_(*interfaces.map(::interfaceType).toTypedArray())
        bean(selected.beanProperties())
    }

    /** What the classes have in common. The input classes also have the setters. */
    private fun sharedInterface(
        name: String,
        classes: List<ModelClass>,
        model: ClientModel,
    ): SourceFile =
        javaInterface(modelPackage, name) {
            model.interfaceDescriptions[name]?.let { javadoc(toJavadoc(it.trim())) }
            val self = self
            val first = classes.first()
            first.properties.forEach { property ->
                val all = classes.map { it to (it.properties.find { other -> other.name == property.name && other.graphQlName == property.graphQlName } ?: return@forEach) }
                val description = classes.mapNotNull { it.descriptions[property.name] }.distinct().singleOrNull()
                val beanProperty = property.toBeanProperty(first.type, description)
                val isSameType = all.all { (owner, other) -> other.toBeanProperty(owner.type).type == beanProperty.type }
                val type = if (isSameType) beanProperty.type else commonType(all, model) ?: return@forEach
                getter(beanProperty, type)
                if (isSameType && classes.all { it.isInput }) {
                    method(beanProperty.setter, returns = self) {
                        describe(beanProperty)
                        parameter(property.name, type)
                    }
                }
            }
        }

    /** An interface which all the classes of the property have. */
    private fun commonType(
        all: List<Pair<ModelClass, Property>>,
        model: ClientModel,
    ): String? {
        val interfaces =
            all.map { (_, property) ->
                model.classes[property.className]
                    ?.interfaces
                    .orEmpty()
                    .toSet()
            }
        val common = interfaces.reduce(Set<String>::intersect).minOrNull() ?: return null
        return all.map { (owner, property) -> wildcardType(typeRef(owner.type, property.graphQlName), interfaceType(common)) }.distinct().singleOrNull()
    }

    /** `List<City1>` is not a `List<City>`, but a `List<? extends City>`. */
    private fun wildcardType(
        ref: TypeRef,
        className: String,
    ): String =
        when (ref.kind) {
            Kind.NON_NULL -> wildcardType(ref.ofType, className)
            Kind.LIST -> "java.util.List<? extends ${wildcardType(ref.ofType, className)}>"
            else -> className
        }

    private fun InterfaceCreator.getter(
        property: BeanProperty,
        type: String = property.type,
    ) = method(property.getter, returns = type) { describe(property) }

    class BeanProperty(
        val name: String,
        val graphQlName: String,
        val type: String,
        val source: Descriptable?,
        val responseName: String,
        val isNullable: Boolean,
        val description: String?,
    ) {
        private val suffix = name.capitalized()
        val getter = "get$suffix"
        val setter = "set$suffix"
    }

    private fun ModelClass.beanProperties() = properties.filter { it != ClientModel.TYPENAME || annotations.needsTypename }.map { it.toBeanProperty(type, descriptions[it.name]) }

    private fun Property.toBeanProperty(
        type: Type,
        description: String? = null,
    ): BeanProperty {
        if (this == ClientModel.TYPENAME) return BeanProperty(name, graphQlName, STRING, null, graphQlName, false, null)
        return BeanProperty(name, graphQlName, javaType(typeRef(type, graphQlName), className ?: scalar), source(type, graphQlName), responseName, isNullable, description)
    }

    private fun source(
        type: Type,
        name: String,
    ): Descriptable = if (type.kind == Kind.INPUT_OBJECT) SchemaUtil.getInputFieldByName(schema, type, name) else SchemaUtil.getFieldByName(schema, type, name)

    private fun typeRef(
        type: Type,
        name: String,
    ): TypeRef = if (type.kind == Kind.INPUT_OBJECT) SchemaUtil.getInputFieldByName(schema, type, name).type else SchemaUtil.getFieldByName(schema, type, name).type

    private fun ClassCreator.bean(properties: List<BeanProperty>) {
        val fields =
            properties.map {
                field(it.name, it.type) {
                    describe(it)
                    annotations.onField(this, it)
                }
            }
        properties.zip(fields).forEach { (property, field) ->
            method(property.getter, returns = field.type) { body { return_("this.$field") } }
            method(property.setter, returns = self) {
                val value = parameter(field.name, field.type)
                body {
                    code("this.$field = $value;")
                    return_("this")
                }
            }
        }
        equalsAndHashCode(fields)
        toStringOf(fields)
    }

    private fun enum(type: Type): SourceFile =
        javaEnum(modelPackage, type.name) {
            describe(type)
            annotations.onLeaf(this, type)
            type.enumValues.forEach { constant(it.name) { describe(it) } }
        }

    /** The clients create the value with `valueOf` and send the result of `toString`. */
    private fun customScalar(type: Type): SourceFile =
        javaClass(modelPackage, type.name) {
            describe(type)
            annotations.onLeaf(this, type)
            val self = self
            val field = field("value", STRING)
            constructor {
                val value = parameter("value", STRING)
                body { code("this.$field = $value;") }
            }
            method("valueOf", returns = self, modifiers = PUBLIC + STATIC) {
                annotations.onScalarFactory(this)
                val value = parameter("value", STRING)
                body { return_("new $self($value)") }
            }
            method("getValue", returns = STRING) { body { return_("this.$field") } }
            method("toString", returns = STRING) {
                annotation("java.lang.Override")
                annotations.onScalarText(this)
                body { return_("this.$field") }
            }
            equalsAndHashCode(listOf(field))
        }

    fun javaType(
        ref: TypeRef,
        className: String?,
    ): String =
        when (ref.kind) {
            Kind.NON_NULL -> javaType(ref.ofType, className)
            Kind.LIST -> "java.util.List<${javaType(ref.ofType, className)}>"
            else -> (className ?: ref.name).let { scalars[it] ?: modelType(it) }
        }

    private fun Documented.describe(element: Descriptable) = describe(element, isDeprecation)

    private fun Documented.describe(property: BeanProperty) {
        property.source?.let { describe(it, isDeprecation, property.description) }
    }

    private fun interfaceType(name: String) = if (name.isGenerated()) modelType(name) else name

    fun modelType(name: String) = "$modelPackage.$name"
}

/** The description of the operation and of its parameters. */
internal fun Documented.describe(
    operation: Operation,
    isDeprecation: Predicate<String>,
) {
    val parameters = operation.parameters.mapNotNull { parameter -> parameter.value.description?.let { toJavaName(parameter.name) to it } }.toMap()
    describe(operation.field, isDeprecation, operation.description, parameters)
}

/** Writes the files and deletes the other Java files of the packages. */
internal fun writeTo(
    sourceFolder: Path,
    packages: Set<String>,
    files: List<SourceFile>,
): GeneratedChanges = GeneratedFolders(sourceFolder, packages.map { it.replace('.', '/') }.toSet()).write(files)
