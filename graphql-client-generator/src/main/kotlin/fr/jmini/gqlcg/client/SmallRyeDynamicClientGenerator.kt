package fr.jmini.gqlcg.client

import fr.jmini.genovify.core.SourceFile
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

/**
 * Generates a class with a method for each selected operation, on top of the dynamic client of SmallRye. There is no model: an input
 * object is a map, the response is read with the methods of `Response`.
 */
class SmallRyeDynamicClientGenerator(
    private val schema: Schema,
    private val packageName: String,
    private val className: String,
) {
    fun generate(selected: SelectedOperations): SourceFile =
        javaClass(packageName, className) {
            val operations = OperationDocuments(schema).of(selected)
            val constants = operations.map { field(constantName(it.name), STRING, textBlock(it.text), PRIVATE + STATIC + FINAL) }
            requireUnique(constants.map { "$it" }, "operations")
            val client = field("client", CLIENT, modifiers = PRIVATE + FINAL)
            constructor {
                val parameter = parameter("client", CLIENT)
                body { code("this.$client = $parameter;") }
            }
            operations.zip(constants).forEach { (operation, document) ->
                method(toJavaName(operation.name), returns = RESPONSE) {
                    throws_("java.util.concurrent.ExecutionException", "java.lang.InterruptedException")
                    val parameters = operation.variables.map { it to parameter(toJavaName(it.name), javaType(it.value.arg.type)) }
                    body {
                        if (parameters.isEmpty()) {
                            return_("$client.executeSync($document)")
                        } else {
                            val variables = localVar(uniqueName("variables"), MAP, "new ${type("java.util.HashMap")}<>()")
                            // An optional argument without value is not sent: the server uses its default value
                            parameters.forEach { (variable, parameter) ->
                                val put = "$variables.put(${literal(variable.name)}, $parameter);"
                                if (variable.value.isNonNull) code(put) else if_("$parameter != null") { code(put) }
                            }
                            return_("$client.executeSync($document, $variables)")
                        }
                    }
                }
            }
        }

    private fun javaType(ref: TypeRef): String =
        when (ref.kind) {
            Kind.NON_NULL -> javaType(ref.ofType)
            Kind.LIST -> "java.util.List<${javaType(ref.ofType)}>"
            Kind.INPUT_OBJECT -> MAP
            else -> JSON_TYPES[ref.name] ?: STRING
        }

    private companion object {
        const val MAP = "java.util.Map<java.lang.String, java.lang.Object>"
        const val CLIENT = "io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClient"
        const val RESPONSE = "io.smallrye.graphql.client.Response"

        /** The enums and the custom scalars are strings. */
        val JSON_TYPES = mapOf("Int" to "java.lang.Integer", "Float" to "java.lang.Double", "Boolean" to "java.lang.Boolean")
    }
}
