package fr.jmini.gqlcg.client

import fr.jmini.genovify.core.GeneratedChanges
import fr.jmini.genovify.core.SourceFile
import fr.jmini.genovify.java.InterfaceCreator
import fr.jmini.genovify.java.javaClass
import fr.jmini.genovify.java.javaInterface
import fr.jmini.genovify.java.literal
import fr.jmini.genovify.java.type
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.TypeRef
import fr.jmini.gqlcg.query.SelectedOperations
import fr.jmini.gqlcg.schema.internal.describe
import fr.jmini.gqlcg.schema.internal.named
import fr.jmini.gqlcg.schema.internal.toJavaName
import java.nio.file.Path
import java.util.function.Predicate

/**
 * Generates a type-safe client of MicroProfile GraphQL, as implemented by SmallRye: an interface with a method for each selected
 * operation, and the classes with the selected fields.
 *
 * @param configKey name of the client in the configuration, see `@GraphQLClientApi`
 * @param scalarTypes qualified Java class by name of scalar, for example `Date` to `java.time.LocalDate`. The class needs a static
 * method `parse`, `of` or `valueOf` with a string, and the inverse `toString`. A small class is generated for the other custom scalars
 * @param isDeprecation tells from the reason in the schema if a deprecated element is `@Deprecated` in the Java code. By default all are.
 * For a server which uses the deprecation for something else, such as a preview
 */
class SmallRyeClientGenerator
    @JvmOverloads
    constructor(
        private val schema: Schema,
        private val apiPackage: String,
        private val apiName: String,
        private val modelPackage: String,
        private val configKey: String? = null,
        scalarTypes: Map<String, String> = emptyMap(),
        private val isDeprecation: Predicate<String> = Predicate { true },
    ) {
        private val scalars = SCALARS + scalarTypes
        private val classes = ModelGenerator(schema, modelPackage, scalars, isDeprecation, SmallRyeAnnotations)

        /**
         * Writes the client to a source folder, for example `src/main/java`.
         *
         * The packages of the interface and of the classes must contain only generated code: their other Java files are **deleted**, since
         * they come from a previous run. The packages below them are not changed. Nothing changes if the generation fails.
         */
        fun generateTo(
            sourceFolder: Path,
            selected: SelectedOperations,
        ): GeneratedChanges = writeTo(sourceFolder, setOf(apiPackage, modelPackage), generate(selected))

        /** The files of the client, to write or to compare them. */
        fun generate(selected: SelectedOperations): List<SourceFile> {
            val model = ClientModel(schema, selected)
            return listOf(api(model)) + classes.generate(model)
        }

        private fun api(model: ClientModel): SourceFile =
            javaInterface(apiPackage, apiName) {
                if (configKey == null) annotation(CLIENT_API) else annotation(CLIENT_API, "configKey" to literal(configKey))
                model.operations.forEach { operation(it) }
            }

        private fun InterfaceCreator.operation(operation: Operation) {
            method(toJavaName(operation.name), returns = classes.javaType(operation.field.type, operation.className ?: operation.scalar)) {
                describe(operation, isDeprecation)
                annotation(if (operation.isMutation) "$MICROPROFILE.Mutation" else "$MICROPROFILE.Query", literal(operation.field.name))
                operation.parameters.forEach { parameter ->
                    val ref = parameter.value.arg.type
                    checkVariable(ref.named().name, "${operation.name}(${parameter.name})")
                    parameter(toJavaName(parameter.name), parameterType(ref, parameter.className)) {
                        parameter.path?.let { annotation(NESTED_PARAMETER, literal(it)) }
                        annotation(NAME, literal(parameter.value.arg.name))
                        if (parameter.value.isNonNull) annotation(NON_NULL)
                        if (ref.named().name == "ID") annotation("$MICROPROFILE.Id")
                    }
                }
            }
        }

        /** The client writes the type of a variable from the Java class: `$since: DateTime` */
        private fun checkVariable(
            scalar: String,
            path: String,
        ) {
            val javaClass = scalars[scalar]?.takeIf { scalar !in SCALARS } ?: return
            val variableType = VARIABLE_TYPES[javaClass] ?: javaClass.substringAfterLast('.')
            check(variableType == scalar) { "'$path' is a $scalar, the client would send a $variableType for $javaClass. Do not map this scalar" }
        }

        /** The items have the annotation which is necessary for the type of the variable: `[String!]`. */
        private fun parameterType(
            ref: TypeRef,
            className: String?,
        ): String =
            when (ref.kind) {
                Kind.NON_NULL -> parameterType(ref.ofType, className)
                Kind.LIST -> "java.util.List<${if (ref.ofType.kind == Kind.NON_NULL) "@$NON_NULL " else ""}${parameterType(ref.ofType, className)}>"
                else -> scalars[ref.name] ?: classes.modelType(className ?: ref.name)
            }

        private companion object {
            const val NON_NULL = "$MICROPROFILE.NonNull"
            const val CLIENT_API = "io.smallrye.graphql.client.typesafe.api.GraphQLClientApi"
            const val NESTED_PARAMETER = "io.smallrye.graphql.client.typesafe.api.NestedParameter"

            /** The names that the client gives to the types of Java, if it is not their simple name. */
            val VARIABLE_TYPES =
                mapOf("LocalDate" to "Date", "LocalTime" to "Time", "OffsetTime" to "Time", "LocalDateTime" to "DateTime", "OffsetDateTime" to "DateTime", "ZonedDateTime" to "DateTime", "Instant" to "DateTime")
                    .mapKeys { "java.time.${it.key}" } + mapOf("java.util.UUID" to "String", "java.lang.Long" to "BigInteger")
        }
    }
