package fr.jmini.gqlcg.schema

import fr.jmini.genovify.core.SourceFile
import fr.jmini.genovify.java.ClassCreator
import fr.jmini.genovify.java.JavaBlock
import fr.jmini.genovify.java.PUBLIC
import fr.jmini.genovify.java.STATIC
import fr.jmini.genovify.java.javaClass
import fr.jmini.genovify.java.literal
import fr.jmini.genovify.java.type
import fr.jmini.gql.schema.SchemaUtil
import fr.jmini.gql.schema.model.Directive
import fr.jmini.gql.schema.model.EnumValue
import fr.jmini.gql.schema.model.Field
import fr.jmini.gql.schema.model.InputValue
import fr.jmini.gql.schema.model.IntrospectionMember
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.MutationType
import fr.jmini.gql.schema.model.QueryType
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.SubscriptionType
import fr.jmini.gql.schema.model.Type
import fr.jmini.gql.schema.model.TypeRef
import fr.jmini.gqlcg.schema.internal.capitalized

/**
 * Generates a class which creates the objects of a schema, for example as data of a test.
 *
 * @param splitMethods if each element has its own method, for a schema which is too long for one method
 */
class SchemaDataGenerator
    @JvmOverloads
    constructor(
        private val schema: Schema,
        private val packageName: String,
        private val className: String,
        private val splitMethods: Boolean = false,
    ) {
        fun generate(): SourceFile =
            javaClass(packageName, className) {
                if (splitMethods) {
                    // By identity: two elements can be equal
                    val paths = SchemaUtil.getAllElements(schema)
                    paths.forEach { (element, path) -> create(element, methodName(path), "item") { "${methodName(checkNotNull(paths[it]))}()" } }
                } else {
                    create(schema, "createSchema", "schema") { null }
                }
            }

        private fun ClassCreator.create(
            element: IntrospectionMember,
            methodName: String,
            variable: String,
            reference: (IntrospectionMember) -> String?,
        ) {
            method(methodName, returns = typeOf(element), modifiers = PUBLIC + STATIC) {
                body {
                    Literals(this, reference).create(element, variable)
                    return_(variable)
                }
            }
        }

        private fun methodName(path: List<IntrospectionMember>) = "create" + SchemaUtil.getPathAsString(path, "", "$")

        /**
         * Writes the elements in a block, the nested ones first.
         *
         * @param reference the expression for a nested element, if it is created somewhere else
         */
        private class Literals(
            private val block: JavaBlock,
            private val reference: (IntrospectionMember) -> String?,
        ) {
            private val counters = mutableMapOf<String, Int>()

            fun create(
                element: IntrospectionMember,
                name: String,
            ) {
                val type = typeOf(element)
                val values = properties(element).filterValues { it != null }.mapValues { (property, value) -> expression(property, value) }
                val variable = block.localVar(name, type, "new $type()")
                values.forEach { (property, value) -> block.code("$variable.set${property.capitalized()}($value);") }
            }

            private fun expression(
                property: String,
                value: Any?,
            ): String =
                when (value) {
                    is IntrospectionMember -> nested(property, value)
                    is List<*> -> "$ARRAYS.asList(${elements(property, value)})"
                    is Kind -> "${type(Kind::class.java.name)}.$value"
                    else -> literal(value)
                }

            private fun elements(
                property: String,
                values: List<*>,
            ) = if (values.all { it is IntrospectionMember }) {
                // The empty comments keep one element on each line when the file is formatted
                values.map { nested(property, it as IntrospectionMember) }.joinToString(",") { " //\n        $it" }
            } else {
                values.joinToString { literal(it) }
            }

            private fun nested(
                property: String,
                element: IntrospectionMember,
            ): String {
                val number = counters.merge(property, 1, Int::plus)
                val name = "%s%03d".format(property, number)
                val expression = reference(element)
                if (expression == null) create(element, name) else block.localVar(name, typeOf(element), expression)
                return name
            }
        }

        private companion object {
            val ARRAYS = type("java.util.Arrays")

            fun typeOf(element: IntrospectionMember) = type(element.javaClass.name)

            /** In the order of the setters. */
            fun properties(element: IntrospectionMember): Map<String, Any?> =
                when (element) {
                    is Directive -> {
                        mapOf(
                            "name" to element.name,
                            "description" to element.description,
                            "isRepeatable" to element.isRepeatable,
                            "locations" to element.locations,
                            "args" to element.args,
                        )
                    }

                    is EnumValue -> {
                        mapOf(
                            "name" to element.name,
                            "description" to element.description,
                            "isDeprecated" to element.isDeprecated,
                            "deprecationReason" to element.deprecationReason,
                        )
                    }

                    is Field -> {
                        mapOf(
                            "name" to element.name,
                            "description" to element.description,
                            "args" to element.args,
                            "type" to element.type,
                            "isDeprecated" to element.isDeprecated,
                            "deprecationReason" to element.deprecationReason,
                        )
                    }

                    is InputValue -> {
                        mapOf(
                            "name" to element.name,
                            "description" to element.description,
                            "isDeprecated" to element.isDeprecated,
                            "deprecationReason" to element.deprecationReason,
                            "type" to element.type,
                            "defaultValue" to element.defaultValue,
                        )
                    }

                    is MutationType -> {
                        mapOf("name" to element.name)
                    }

                    is QueryType -> {
                        mapOf("name" to element.name)
                    }

                    is SubscriptionType -> {
                        mapOf("name" to element.name)
                    }

                    is Schema -> {
                        mapOf(
                            "description" to element.description,
                            "queryType" to element.queryType,
                            "mutationType" to element.mutationType,
                            "subscriptionType" to element.subscriptionType,
                            "types" to element.types,
                            "directives" to element.directives,
                        )
                    }

                    is Type -> {
                        mapOf(
                            "kind" to element.kind,
                            "name" to element.name,
                            "description" to element.description,
                            "fields" to element.fields,
                            "inputFields" to element.inputFields,
                            "interfaces" to element.interfaces,
                            "enumValues" to element.enumValues,
                            "possibleTypes" to element.possibleTypes,
                            "specifiedByURL" to element.specifiedByURL,
                        )
                    }

                    is TypeRef -> {
                        mapOf("kind" to element.kind, "name" to element.name, "ofType" to element.ofType)
                    }

                    else -> {
                        error("Unexpected element: $element")
                    }
                }
        }
    }
