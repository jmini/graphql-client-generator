package fr.jmini.gqlcg.builder

import fr.jmini.genovify.core.SourceFile
import fr.jmini.genovify.java.ClassCreator
import fr.jmini.genovify.java.Documented
import fr.jmini.genovify.java.JavaType
import fr.jmini.genovify.java.PUBLIC
import fr.jmini.genovify.java.STATIC
import fr.jmini.genovify.java.javaClass
import fr.jmini.genovify.java.literal
import fr.jmini.genovify.java.type
import fr.jmini.gql.schema.SchemaUtil
import fr.jmini.gql.schema.model.Descriptable
import fr.jmini.gql.schema.model.Field
import fr.jmini.gql.schema.model.InputValue
import fr.jmini.gql.schema.model.Kind
import fr.jmini.gql.schema.model.Schema
import fr.jmini.gql.schema.model.Type
import fr.jmini.gqlcg.schema.internal.capitalized
import fr.jmini.gqlcg.schema.internal.describe
import fr.jmini.gqlcg.schema.internal.isLeaf
import fr.jmini.gqlcg.schema.internal.isRequired
import fr.jmini.gqlcg.schema.internal.named
import java.util.function.Predicate
import javax.lang.model.SourceVersion

/**
 * Generates the builders of a schema: with them, a query is written in Java and checked by the compiler.
 *
 * @param rootName simple name of the class to start with
 * @param scalarCorrections name of the right scalar by field, when the schema has a wrong one: `Board.id` to `BoardID`. The builders
 * contain it, a query needs no hint
 * @param isDeprecation tells from the reason in the schema if a deprecated element is `@Deprecated` in the Java code. By default all are.
 * For a server which uses the deprecation for something else, such as a preview
 */
class BuilderGenerator
    @JvmOverloads
    constructor(
        private val schema: Schema,
        private val packageName: String,
        private val rootName: String,
        private val scalarCorrections: Map<String, String> = emptyMap(),
        private val isDeprecation: Predicate<String> = Predicate { true },
    ) {
        fun generate(): List<SourceFile> {
            checkCorrections()
            return listOf(root()) +
                schema.types
                    .filter { it.kind in setOf(Kind.OBJECT, Kind.INTERFACE, Kind.UNION) && !it.name.startsWith("__") }
                    .sortedBy { it.name }
                    .map(::builder) +
                schema.types
                    .filter { it.kind == Kind.INPUT_OBJECT }
                    .sortedBy { it.name }
                    .map(::inputBuilder)
        }

        /** A correction which is wrong or not needed any more is an error, a new version of the schema can solve it. */
        private fun checkCorrections() {
            val scalars =
                schema.types
                    .filter { it.kind == Kind.SCALAR }
                    .map { it.name }
                    .toSet()
            val problems =
                scalarCorrections.mapNotNull { (path, scalar) ->
                    val field =
                        schema.types
                            .find { it.name == path.substringBefore('.') }
                            ?.fields
                            ?.find { it.name == path.substringAfter('.', "") }
                    when {
                        field == null -> "'$path' is not a field of the schema"
                        field.type.named().kind != Kind.SCALAR -> "'$path' is not a scalar"
                        field.type.named().name == scalar -> "'$path' is already a $scalar in the schema, remove the correction"
                        scalar !in scalars -> "'$scalar' is not a scalar of the schema, in the correction of '$path'"
                        else -> null
                    }
                }
            check(problems.isEmpty()) { problems.joinToString("\n") }
        }

        /** The arguments of `$_field` which select a scalar or an enum. */
        private fun leafArguments(
            type: Type,
            field: Field,
        ) = listOfNotNull(field.name, scalarCorrections["${type.name}.${field.name}"]).joinToString { literal(it) }

        private fun root(): SourceFile =
            javaClass(packageName, rootName) {
                javadoc("Selects the operations of a client.")
                val self = self
                val roots =
                    listOfNotNull(
                        SchemaUtil.getQueryType(schema)?.let { "query" to builderOf(it.name) },
                        SchemaUtil.getMutationType(schema)?.let { "mutation" to builderOf(it.name) },
                    ).map { (name, builder) -> field(name, builder, "new $builder()") to builder }
                roots.forEach { (root, builder) ->
                    method(root.name, returns = self) {
                        val selection = parameter("selection", CONSUMER.of(builder))
                        body {
                            code("$selection.accept(this.$root);")
                            return_("this")
                        }
                    }
                }
                method("build", returns = OPERATIONS) {
                    val values = listOf("query", "mutation").map { name -> roots.find { it.first.name == name }?.let { "this.$name.\$_build()" } ?: "null" }
                    body { return_("new $OPERATIONS(${values.joinToString()})") }
                }
            }

        private fun builder(type: Type): SourceFile =
            javaClass(packageName, "${type.name}$SUFFIX") {
                describe(type)
                extends_(TYPE_BUILDER.of(self))
                constructor { body { code("super(${literal(type.name)});") } }
                val fields = type.fields.orEmpty()
                val leaves = fields.filter { it.type.isLeaf && it.isDeprecated != true && it.args.orEmpty().none { arg -> arg.isRequired } }
                if (leaves.isNotEmpty()) allFields(type, leaves)
                fields.forEach { if (it.type.isLeaf) leaf(type, it) else composite(it) }
                type.possibleTypes.orEmpty().forEach { possibleType(it.name) }
                fields.filter { it.args.orEmpty().isNotEmpty() }.forEach { args(it) }
            }

        private fun inputBuilder(type: Type): SourceFile =
            javaClass(packageName, "${type.name}$SUFFIX") {
                describe(type)
                extends_(INPUT_BUILDER.of(self))
                constructor { body { code("super(${literal(type.name)});") } }
                method("\$_addAllFields", returns = self) {
                    javadoc("Selects all the fields. A field which is selected again keeps its last selection.")
                    body {
                        type.inputFields.forEach { code("\$_field(${literal(it.name)});") }
                        return_("this")
                    }
                }
                type.inputFields.forEach { inputValue(it, "\$_field", INPUT_FIELD_BUILDER) }
            }

        /** An argument or a field of an input type. */
        private fun ClassCreator.inputValue(
            value: InputValue,
            function: String,
            optionsType: JavaType,
        ) {
            val name = literal(value.name)
            val builder = if (value.type.isLeaf) null else builderOf(value.type.named().name)
            method(methodName(value.name), returns = self) {
                describe(value)
                body { return_("$function($name)") }
            }
            if (builder == null) {
                method(methodName(value.name), returns = self) {
                    describe(value)
                    val options = parameter("options", CONSUMER.of(optionsType))
                    body { return_("$function($name, $options)") }
                }
                return
            }
            for (withOptions in listOf(false, true)) {
                method(methodName(value.name), returns = self) {
                    describe(value)
                    val selection = parameter("selection", CONSUMER.of(builder))
                    val options = if (withOptions) ", ${parameter("options", CONSUMER.of(optionsType))}" else ""
                    body { return_("$function($name, new $builder(), $selection$options)") }
                }
            }
        }

        private fun ClassCreator.allFields(
            type: Type,
            fields: List<Field>,
        ) {
            method("\$_addAllFields", returns = self) {
                javadoc("Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.")
                body {
                    fields.forEach { code("\$_field(${leafArguments(type, it)});") }
                    return_("this")
                }
            }
        }

        private fun ClassCreator.leaf(
            type: Type,
            field: Field,
        ) {
            val name = leafArguments(type, field)
            method(methodName(field.name), returns = self) {
                describe(field)
                body { return_("\$_field($name)") }
            }
            val fieldBuilder = fieldBuilder(field)
            method(methodName(field.name), returns = self) {
                describe(field)
                val options = parameter("options", CONSUMER.of(fieldBuilder))
                body { return_("\$_field($name, new $fieldBuilder(), $options)") }
            }
        }

        private fun ClassCreator.composite(field: Field) {
            val name = literal(field.name)
            val builder = builderOf(field.type.named().name)
            val fieldBuilder = fieldBuilder(field)
            for (withOptions in listOf(false, true)) {
                method(methodName(field.name), returns = self) {
                    describe(field)
                    val selection = parameter("selection", CONSUMER.of(builder))
                    val options = if (withOptions) ", new $fieldBuilder(), ${parameter("options", CONSUMER.of(fieldBuilder))}" else ""
                    body { return_("\$_field($name, new $builder(), $selection$options)") }
                }
                method(methodName(field.name), returns = self) {
                    describe(field)
                    val selection = parameter("selection", builder)
                    val options = if (withOptions) ", new $fieldBuilder(), ${parameter("options", CONSUMER.of(fieldBuilder))}" else ""
                    body { return_("\$_field($name, $selection$options)") }
                }
            }
        }

        private fun ClassCreator.possibleType(typeName: String) {
            val builder = builderOf(typeName)
            method("\$_on$typeName", returns = self) {
                val selection = parameter("selection", CONSUMER.of(builder))
                body { return_("\$_on(new $builder(), $selection)") }
            }
            method("\$_on$typeName", returns = self) {
                val selection = parameter("selection", builder)
                body { return_("\$_on($selection)") }
            }
        }

        private fun ClassCreator.args(field: Field) {
            class_(argsName(field), modifiers = PUBLIC + STATIC) {
                javadoc("Arguments of <code>${field.name}</code>. The required ones are always parameters of the method.")
                extends_(FIELD_BUILDER.of(self))
                method("\$_addAllArgs", returns = self) {
                    body {
                        field.args.forEach { code("\$_arg(${literal(it.name)});") }
                        return_("this")
                    }
                }
                field.args.forEach { inputValue(it, "\$_arg", ARG_BUILDER) }
            }
        }

        private fun ClassCreator.fieldBuilder(field: Field): JavaType = if (field.args.isNullOrEmpty()) WITHOUT_ARGS else self.member(argsName(field))

        private fun argsName(field: Field) = "${field.name.capitalized()}Args"

        private fun builderOf(typeName: String) = type("$packageName.$typeName$SUFFIX")

        private fun Documented.describe(element: Descriptable) = describe(element, isDeprecation)

        /** The methods of `Object` without parameter can not be used. */
        private fun methodName(name: String) = if (SourceVersion.isKeyword(name) || name in METHODS_OF_OBJECT) "${name}_" else name

        private companion object {
            const val SUFFIX = "CgBuilder"
            const val QUERY_PACKAGE = "fr.jmini.gqlcg.query"
            val CONSUMER = type("java.util.function.Consumer")
            val OPERATIONS = type("$QUERY_PACKAGE.SelectedOperations")
            val TYPE_BUILDER = type("$QUERY_PACKAGE.CgTypeBuilder")
            val FIELD_BUILDER = type("$QUERY_PACKAGE.CgFieldBuilder")
            val ARG_BUILDER = type("$QUERY_PACKAGE.CgArgBuilder")
            val INPUT_BUILDER = type("$QUERY_PACKAGE.CgInputBuilder")
            val INPUT_FIELD_BUILDER = type("$QUERY_PACKAGE.CgInputFieldBuilder")
            val WITHOUT_ARGS = type("$QUERY_PACKAGE.CgFieldBuilder.WithoutArgs")
            val METHODS_OF_OBJECT = setOf("getClass", "hashCode", "toString", "clone", "finalize", "notify", "notifyAll", "wait")
        }
    }
