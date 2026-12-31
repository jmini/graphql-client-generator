package fr.jmini.gqlcg.schema.internal

import fr.jmini.genovify.java.Documented
import fr.jmini.genovify.java.javadocText
import fr.jmini.gql.schema.model.Deprecable
import fr.jmini.gql.schema.model.Descriptable
import fr.jmini.gql.schema.model.InputValue
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.TypeRef
import java.util.function.Predicate
import javax.lang.model.SourceVersion

fun String.capitalized() = replaceFirstChar(Char::uppercaseChar)

/** GraphQL accepts the keywords of Java as names. */
fun toJavaName(name: String) = if (SourceVersion.isKeyword(name)) "_$name" else name

/** The type without the lists and the "not null". */
fun TypeRef.named(): TypeRef = ofType?.named() ?: this

private val LEAVES = setOf(Kind.SCALAR, Kind.ENUM)

/** A scalar or an enum. */
val TypeRef.isLeaf get() = named().kind in LEAVES

/** As in a GraphQL document: `[ID!]!` */
fun TypeRef.toGraphQl(): String =
    when (kind) {
        Kind.NON_NULL -> "${ofType.toGraphQl()}!"
        Kind.LIST -> "[${ofType.toGraphQl()}]"
        else -> name
    }

/** The server refuses the query without this argument. */
val InputValue.isRequired get() = type.kind == Kind.NON_NULL && defaultValue == null

/**
 * @param isDeprecation tells from the reason in the schema if the deprecated element is deprecated in the Java code too
 * @param description instead of the one of the schema
 * @param parameters descriptions of the parameters, by name
 */
fun Documented.describe(
    element: Descriptable,
    isDeprecation: Predicate<String>,
    description: String? = null,
    parameters: Map<String, String> = emptyMap(),
) {
    val deprecated = element is Deprecable && element.isDeprecated == true && isDeprecation.test(element.deprecationReason.orEmpty())
    val reason = if (deprecated) "@deprecated ${toJavadoc((element as Deprecable).deprecationReason.orEmpty())}".trim() else null
    val tags = parameters.map { (name, text) -> "@param $name ${toJavadoc(text.trim())}" } + listOfNotNull(reason)
    val text = listOf(toJavadoc((description ?: element.description).orEmpty().trim()), tags.joinToString("\n")).filter { it.isNotEmpty() }.joinToString("\n\n")
    if (text.isNotEmpty()) javadoc(text)
    if (deprecated) annotation("java.lang.Deprecated")
}

/** The description is a text, not HTML: its characters are escaped and its lines kept. */
fun toJavadoc(text: String): String {
    val lines = javadocText(text).lines()
    return lines.mapIndexed { index, line -> if (line.isBlank() || lines.getOrNull(index + 1).isNullOrBlank()) line else "$line<br>" }.joinToString("\n")
}
