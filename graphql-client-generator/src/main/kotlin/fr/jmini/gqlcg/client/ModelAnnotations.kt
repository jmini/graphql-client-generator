package fr.jmini.gqlcg.client

import fr.jmini.genovify.java.Annotated
import fr.jmini.genovify.java.annotationOf
import fr.jmini.genovify.java.arrayLines
import fr.jmini.genovify.java.literal
import fr.jmini.genovify.java.type
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.Type

internal const val MICROPROFILE = "org.eclipse.microprofile.graphql"
internal const val NAME = "$MICROPROFILE.Name"

/** How a client reads and writes the classes of the model. */
internal interface ModelAnnotations {
    /** A class without selected field needs one for the name of its type. */
    val needsTypename: Boolean

    /** @param subtypes qualified class names by type name */
    fun onInterface(
        target: Annotated,
        selected: ModelClass,
        subtypes: Map<String, String>,
    )

    /** @param isPossibleType if the class has the interface of a selection with several types */
    fun onClass(
        target: Annotated,
        selected: ModelClass,
        isPossibleType: Boolean,
    )

    fun onField(
        target: Annotated,
        property: ModelGenerator.BeanProperty,
    )

    /** An enum or a custom scalar. */
    fun onLeaf(
        target: Annotated,
        type: Type,
    ) {}

    fun onScalarFactory(target: Annotated) {}

    fun onScalarText(target: Annotated) {}
}

/** MicroProfile GraphQL and JSON-B. */
internal object SmallRyeAnnotations : ModelAnnotations {
    private const val JSONB = "jakarta.json.bind.annotation"

    override val needsTypename = true

    override fun onInterface(
        target: Annotated,
        selected: ModelClass,
        subtypes: Map<String, String>,
    ) {
        val isUnion = selected.type.kind == Kind.UNION
        target.annotation(if (isUnion) "io.smallrye.graphql.api.Union" else "$MICROPROFILE.Interface")
        if (isUnion) target.annotation(NAME, literal(selected.type.name))
        val values = subtypes.map { (name, className) -> annotationOf("$JSONB.JsonbSubtype", "alias" to literal(name), "type" to "${type(className)}.class") }
        target.annotation("$JSONB.JsonbTypeInfo", "key" to literal("__typename"), "value" to arrayLines(values))
    }

    override fun onClass(
        target: Annotated,
        selected: ModelClass,
        isPossibleType: Boolean,
    ) = target.annotation(if (selected.isInput) "$MICROPROFILE.Input" else "$MICROPROFILE.Type", literal(selected.type.name))

    override fun onField(
        target: Annotated,
        property: ModelGenerator.BeanProperty,
    ) {
        // For the client, a field with this annotation is an alias
        if (property.name != property.graphQlName) target.annotation(NAME, literal(property.graphQlName))
        if (property.isNullable) target.annotation("$JSONB.JsonbProperty", "value" to literal(property.graphQlName), "nillable" to "true")
    }

    override fun onLeaf(
        target: Annotated,
        type: Type,
    ) = target.annotation(NAME, literal(type.name))
}

/**
 * Jackson. Only the package `com.fasterxml.jackson.annotation`, which Jackson 2 and Jackson 3 use.
 *
 * The application can configure Jackson for its own classes: the annotations do not depend on it.
 */
internal object JacksonAnnotations : ModelAnnotations {
    private const val JACKSON = "com.fasterxml.jackson.annotation"
    private val visibility = type("$JACKSON.JsonAutoDetect.Visibility")
    private val include = type("$JACKSON.JsonInclude.Include")
    private val id = type("$JACKSON.JsonTypeInfo.Id")

    override val needsTypename = false

    override fun onInterface(
        target: Annotated,
        selected: ModelClass,
        subtypes: Map<String, String>,
    ) {
        target.annotation("$JACKSON.JsonTypeInfo", "use" to "$id.NAME", "property" to literal("__typename"))
        val values = subtypes.map { (name, className) -> annotationOf("$JACKSON.JsonSubTypes.Type", "name" to literal(name), "value" to "${type(className)}.class") }
        target.annotation("$JACKSON.JsonSubTypes", arrayLines(values))
    }

    override fun onClass(
        target: Annotated,
        selected: ModelClass,
        isPossibleType: Boolean,
    ) {
        // The names of the getters do not always give the name of the field: getXIndex()
        target.annotation("$JACKSON.JsonAutoDetect", "fieldVisibility" to "$visibility.ANY", "getterVisibility" to "$visibility.NONE", "isGetterVisibility" to "$visibility.NONE", "setterVisibility" to "$visibility.NONE")
        if (selected.isInput) target.annotation("$JACKSON.JsonInclude", "$include.NON_NULL")
        // The class is also the type of other fields, where the query does not ask for '__typename'
        if (isPossibleType) target.annotation("$JACKSON.JsonTypeInfo", "use" to "$id.NONE")
    }

    override fun onField(
        target: Annotated,
        property: ModelGenerator.BeanProperty,
    ) {
        target.annotation("$JACKSON.JsonProperty", literal(property.responseName))
        if (property.isNullable) target.annotation("$JACKSON.JsonInclude", "$include.ALWAYS")
    }

    override fun onScalarFactory(target: Annotated) = target.annotation("$JACKSON.JsonCreator")

    override fun onScalarText(target: Annotated) = target.annotation("$JACKSON.JsonValue")
}
