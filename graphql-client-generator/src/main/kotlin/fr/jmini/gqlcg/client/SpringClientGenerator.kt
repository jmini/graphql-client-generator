package fr.jmini.gqlcg.client

import fr.jmini.genovify.core.GeneratedChanges
import fr.jmini.genovify.core.SourceFile
import fr.jmini.genovify.core.chain
import fr.jmini.genovify.java.ClassCreator
import fr.jmini.genovify.java.FINAL
import fr.jmini.genovify.java.PRIVATE
import fr.jmini.genovify.java.STATIC
import fr.jmini.genovify.java.javaClass
import fr.jmini.genovify.java.literal
import fr.jmini.genovify.java.textBlock
import fr.jmini.genovify.java.type
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.TypeRef
import fr.jmini.gqlcg.query.SelectedOperations
import fr.jmini.gqlcg.schema.internal.toJavaName
import java.nio.file.Path
import java.util.function.Predicate

/**
 * Generates a type-safe client for Spring for GraphQL: a class with a method for each selected operation, on top of `GraphQlClient`, and
 * the classes with the selected fields. The methods wait for the response.
 *
 * @param scalarTypes qualified Java class by name of scalar, for example `DateTime` to `java.time.OffsetDateTime`. Jackson must read and
 * write it as the server does. A small class is generated for the other custom scalars
 * @param isDeprecation tells from the reason in the schema if a deprecated element is `@Deprecated` in the Java code. By default all are.
 * For a server which uses the deprecation for something else, such as a preview
 */
class SpringClientGenerator
    @JvmOverloads
    constructor(
        private val schema: Schema,
        private val apiPackage: String,
        private val apiName: String,
        private val modelPackage: String,
        scalarTypes: Map<String, String> = emptyMap(),
        private val isDeprecation: Predicate<String> = Predicate { true },
    ) {
        private val classes = ModelGenerator(schema, modelPackage, SCALARS + scalarTypes, isDeprecation, JacksonAnnotations)

        /**
         * Writes the client to a source folder, for example `src/main/java`.
         *
         * The packages of the client and of the classes must contain only generated code: their other Java files are **deleted**, since
         * they come from a previous run. The packages below them are not changed. Nothing changes if the generation fails.
         */
        fun generateTo(
            sourceFolder: Path,
            selected: SelectedOperations,
        ): GeneratedChanges = writeTo(sourceFolder, setOf(apiPackage, modelPackage), generate(selected))

        /** The files of the client, to write or to compare them. */
        fun generate(selected: SelectedOperations): List<SourceFile> {
            val model = ClientModel(schema, selected)
            val documents = OperationDocuments(schema).of(selected).associate { it.name to it.text }
            return listOf(api(model, documents)) + classes.generate(model)
        }

        private fun api(
            model: ClientModel,
            documents: Map<String, String>,
        ): SourceFile =
            javaClass(apiPackage, apiName) {
                val constants = model.operations.map { field(constantName(it.name), STRING, textBlock(documents.getValue(it.name)), PRIVATE + STATIC + FINAL) }
                requireUnique(constants.map { "$it" }, "operations")
                val client = field("client", CLIENT, modifiers = PRIVATE + FINAL)
                constructor {
                    val parameter = parameter("client", CLIENT)
                    body { code("this.$client = $parameter;") }
                }
                model.operations.zip(constants).forEach { (operation, document) -> operation(operation, "this.$client.document($document)") }
            }

        private fun ClassCreator.operation(
            operation: Operation,
            request: String,
        ) {
            val returnType = classes.javaType(operation.field.type, operation.className ?: operation.scalar)
            method(toJavaName(operation.name), returns = returnType) {
                describe(operation, isDeprecation)
                val parameters = operation.parameters.map { it to parameter(toJavaName(it.name), classes.javaType(it.value.arg.type, it.className)) }
                body {
                    val calls = mutableListOf<String>()
                    if (parameters.isNotEmpty()) {
                        val name = uniqueName("variables")
                        val variables = localVar(name, "java.util.Map<$STRING, java.lang.Object>", "new ${type("java.util.LinkedHashMap")}<>()")
                        // An optional argument without value is not sent: the server uses its default value
                        parameters.forEach { (variable, parameter) ->
                            val put = "$variables.put(${literal(variable.name)}, $parameter);"
                            if (variable.value.isNonNull) code(put) else if_("$parameter != null") { code(put) }
                        }
                        calls += "variables($variables)"
                    }
                    calls += "retrieveSync(${literal(operation.name)})"
                    calls += decode(operation.field.type, returnType)
                    return_(chain(request, *calls.toTypedArray()))
                }
            }
        }

        private fun decode(
            ref: TypeRef,
            returnType: String,
        ): String {
            val value = ref.nullable()
            if (value.kind != Kind.LIST) return "toEntity(${type(returnType)}.class)"
            if (value.ofType.nullable().kind == Kind.LIST) return "toEntity(new ${type("org.springframework.core.ParameterizedTypeReference<$returnType>")}() {\n})"
            return "toEntityList(${type(returnType).arguments.single()}.class)"
        }

        private fun TypeRef.nullable(): TypeRef = if (kind == Kind.NON_NULL) ofType else this

        private companion object {
            const val CLIENT = "org.springframework.graphql.client.GraphQlClient"
        }
    }
