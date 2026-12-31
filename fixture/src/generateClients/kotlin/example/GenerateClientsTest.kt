package example

import fr.jmini.genovify.core.SourceFile
import fr.jmini.genovify.testing.GeneratedFiles
import fr.jmini.gqlcg.client.DocumentGenerator
import fr.jmini.gqlcg.client.SmallRyeClientGenerator
import fr.jmini.gqlcg.client.SmallRyeDynamicClientGenerator
import fr.jmini.gqlcg.client.SpringClientGenerator
import fr.jmini.gqlcg.query.SelectedOperations
import fr.jmini.gqlcg.schema.Schemas
import library.builder.LibraryCg
import library.builder.LibraryCgBuilder
import library.builder.MagazineCgBuilder
import library.builder.QueryCgBuilder
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Files
import java.nio.file.Path
import java.util.function.Consumer

class GenerateClientsTest {
    private val superheroes = Schemas.read(Path.of("src/generateBuilders/resources/superheroes-graphqlschema.json"))

    /** The same client as in the user guide. */
    @Test
    fun countriesExample() {
        val generator = SmallRyeClientGenerator(Schemas.read(EXAMPLE.resolve("codegen/countries-graphqlschema.json")), "countries.api", "CountriesClientApi", "countries.model")
        GeneratedFiles.assertFolderUpToDate(EXAMPLE.resolve("app/src/main/java"), "countries", generator.generate(CountriesQueries.select()))
    }

    @Test
    fun countriesQuarkusExample() {
        val schema = Schemas.read(QUARKUS_EXAMPLE.resolve("codegen/countries-graphqlschema.json"))
        val generator = SmallRyeClientGenerator(schema, "countries.api", "CountriesClientApi", "countries.model", configKey = "countries")
        GeneratedFiles.assertFolderUpToDate(QUARKUS_EXAMPLE.resolve("app/src/main/java"), "countries", generator.generate(CountriesQueries.select()))
    }

    @Test
    fun countriesSpringExample() {
        val generator = SpringClientGenerator(Schemas.read(SPRING_EXAMPLE.resolve("codegen/countries-graphqlschema.json")), "countries.api", "CountriesClient", "countries.model")
        GeneratedFiles.assertFolderUpToDate(SPRING_EXAMPLE.resolve("app/src/main/java"), "countries", generator.generate(CountriesQueries.select()))
    }

    @Test
    fun generateToAFolder(
        @TempDir folder: Path,
    ) {
        val generator = SmallRyeClientGenerator(Schemas.read(EXAMPLE.resolve("codegen/countries-graphqlschema.json")), "countries.api", "CountriesClientApi", "countries.model")
        val old = Files.createDirectories(folder.resolve("countries/model")).resolve("Old.java").also { Files.writeString(it, "") }
        val manual = folder.resolve("countries/Manual.java").also { Files.writeString(it, "") }

        val changes = generator.generateTo(folder, CountriesQueries.select())

        assertThat(changes.deleted).containsExactly("countries/model/Old.java")
        assertThat(changes.written).isEqualTo(changes.generated).contains("countries/api/CountriesClientApi.java", "countries/model/Country.java")
        assertThat(old).doesNotExist()
        assertThat(manual).exists()
        generator.generate(CountriesQueries.select()).forEach { assertThat(folder.resolve(it.path)).hasContent(it.content) }
        assertThat(generator.generateTo(folder, CountriesQueries.select()).written).isEmpty()
    }

    @Test
    fun guide() {
        val files = SmallRyeClientGenerator(superheroes, "guide.api", "SuperheroesClientApi", "guide.model", configKey = "superheroes").generate(GuideQueries.select())
        val dynamic = SmallRyeDynamicClientGenerator(superheroes, "guide.dynamic", "SuperheroesDynamicClient").generate(GuideQueries.select())
        GeneratedFiles.assertFolderUpToDate(SOURCE_FOLDER, "guide", files + dynamic)
    }

    @Test
    fun guideDocuments() {
        val generator = DocumentGenerator(superheroes)
        val files = generator.generate(GuideQueries.select()) + generator.generateVariables(GuideQueries.select())
        GeneratedFiles.assertFolderUpToDate(Path.of("src/clients/resources"), "graphql-documents", files)
    }

    /** The examples which are only in the documentation. */
    @Test
    fun guideLibrary() {
        val files = generate(GuideLibraryQueries.select()).associate { it.path to it.content }
        assertThat(files["a/A.java"]).contains(
            "Library titles(@Name(\"name\") @NonNull String name, @NestedParameter(\"books\") @Name(\"first\") Integer booksFirst)",
            "NamedLibrary getLibraryName(",
            "updateBook(@Name(\"input\") @NonNull UpdateBookInput input)",
        )
        // The title, and the required id
        assertThat(files["m/UpdateBookInput2.java"] ?: files["m/UpdateBookInput.java"]).contains("private String id;", "private String title;").doesNotContain("createdAt")
    }

    @Test
    fun variables() {
        val selected =
            LibraryCg()
                .query { q ->
                    q.nodes({ n -> n.id() }, { f -> f.first() })
                    q.search({ s -> s.`$_onBook` { b -> b.reviews() } }, { f -> f.filter().text() })
                }.mutation { m ->
                    m.addBook { it.errors() }
                    m.updateBook({ it.errors() }, { f -> f.input { i -> i.title().details { d -> d.pages().sequel() } } })
                }.build()
        val files = DocumentGenerator(LibrarySchema.schema, "documents").generateVariables(selected).associate { it.path to it.content }
        assertThat(files.keys).containsExactly("documents/nodes.variables.json", "documents/search.variables.json", "documents/addBook.variables.json", "documents/updateBook.variables.json")
        assertThat(files["documents/nodes.variables.json"]).isEqualTo("{\n    \"ids\": [\n        \"<ID!>\"\n    ],\n    \"first\": \"<Int = 10>\"\n}\n")
        // An object which can contain itself is only its type
        assertThat(files["documents/search.variables.json"]).isEqualTo(
            """
            {
                "filter": {
                    "default": "<Boolean>",
                    "class": "<BookClass>",
                    "since": "<DateTime>",
                    "or": [
                        "<BookFilter!>"
                    ]
                },
                "text": "<String>",
                "reviewsLanguage": "<String!>"
            }

            """.trimIndent(),
        )
        // The selected fields and the required ones
        assertThat(files["documents/updateBook.variables.json"]).isEqualTo(
            """
            {
                "input": {
                    "id": "<ID!>",
                    "title": "<String>",
                    "details": {
                        "pages": "<Int>",
                        "sequel": "<UpdateBookInput>"
                    }
                }
            }

            """.trimIndent(),
        )
        assertThat(files["documents/addBook.variables.json"]).contains("\"tags\": [\n            \"<String!>\"\n        ]")
    }

    @Test
    fun library() {
        val files = SmallRyeClientGenerator(LibrarySchema.schema, "library.api", "LibraryClientApi", "library.model").generate(LibraryQueries.select())
        val dynamic = SmallRyeDynamicClientGenerator(LibrarySchema.schema, "library.dynamic", "LibraryDynamicClient").generate(LibraryQueries.select())
        GeneratedFiles.assertFolderUpToDate(SOURCE_FOLDER, "library", files + dynamic)
    }

    @Test
    fun mappedScalar() {
        val generator = SmallRyeClientGenerator(LibrarySchema.schema, "mapped.api", "MappedClientApi", "mapped.model", scalarTypes = mapOf("DateTime" to "java.time.OffsetDateTime"))
        GeneratedFiles.assertFolderUpToDate(SOURCE_FOLDER, "mapped", generator.generate(MappedQueries.select()))
    }

    @Test
    fun springGuide() = assertSpringUpToDate("guide", SpringClientGenerator(superheroes, "guide.api", "SuperheroesClient", "guide.model").generate(GuideQueries.select()))

    @Test
    fun springLibrary() = assertSpringUpToDate("library", SpringClientGenerator(LibrarySchema.schema, "library.api", "LibraryClient", "library.model").generate(LibraryQueries.select()))

    @Test
    fun springMappedScalar() {
        val generator = SpringClientGenerator(LibrarySchema.schema, "mapped.api", "MappedClient", "mapped.model", scalarTypes = mapOf("DateTime" to "java.time.OffsetDateTime"))
        assertSpringUpToDate("mapped", generator.generate(MappedQueries.select()))
    }

    private fun assertSpringUpToDate(
        folder: String,
        files: List<SourceFile>,
    ) = GeneratedFiles.assertFolderUpToDate(Path.of("src/springClients/java"), folder, files)

    /** The two clients have the same methods and the same classes, only the annotations are different. SmallRye needs a field in a class without selected field. */
    @Test
    fun springHasTheSameModel() {
        val code = { files: List<SourceFile> ->
            files.filter { it.path.startsWith("m/") }.associate { file ->
                file.path to
                    Regex("public [^=;{]*[;{]")
                        .findAll(file.content)
                        .map { it.value }
                        .filter { "Typename(" !in it }
                        .toList()
            }
        }
        val selected = LibraryQueries.select()
        assertThat(code(SpringClientGenerator(LibrarySchema.schema, "a", "A", "m").generate(selected))).isEqualTo(code(generate(selected)))
    }

    @Test
    fun springClientToAFolder(
        @TempDir folder: Path,
    ) {
        val changes = SpringClientGenerator(superheroes, "guide.api", "SuperheroesClient", "guide.model").generateTo(folder, GuideQueries.select())
        assertThat(changes.written).isEqualTo(changes.generated).contains("guide/api/SuperheroesClient.java", "guide/model/Superhero.java")
    }

    @Test
    fun mappedScalarOfAVariable() {
        val selected = LibraryCg().query { q -> q.booksSince({ it.title() }) }.build()
        val generator = SmallRyeClientGenerator(LibrarySchema.schema, "a", "A", "m", scalarTypes = mapOf("DateTime" to "java.sql.Timestamp"))
        assertThatThrownBy { generator.generate(selected) }
            .hasMessage("'booksSince(date)' is a DateTime, the client would send a Timestamp for java.sql.Timestamp. Do not map this scalar")
    }

    @Test
    fun otherUseOfTheDeprecation() {
        val selected = LibraryCg().query { q -> q.library { l -> l.books { b -> b.nodes { n -> n.oldTitle() } } } }.build()
        val book = { isDeprecation: (String) -> Boolean ->
            SmallRyeClientGenerator(LibrarySchema.schema, "a", "A", "m", isDeprecation = isDeprecation).generate(selected).single { it.path == "m/Book.java" }.content
        }
        assertThat(book { it == "Use title" }).contains("@Deprecated", "@deprecated Use title")
        assertThat(book { it != "Use title" }).doesNotContain("@Deprecated").doesNotContain("@deprecated").contains("getOldTitle()")
    }

    @Test
    fun descriptionOfAnOperation() {
        val api = { query: (QueryCgBuilder) -> Unit -> generate(LibraryCg().query(query).build()).single { it.path == "a/A.java" }.content }
        val onTheType = api { q -> q.library { l -> l.name().`$_hints` { it.alias("nameOfTheLibrary").description("Finds the name,\nas <text>.") } } }
        assertThat(onTheType).contains("    /**\n     * Finds the name,<br>\n     * as &lt;text&gt;.\n     */\n    @Query(\"library\")")
        val tag = api { q -> q.library { l -> l.name().`$_hints` { it.description("Ask\n@someone") } } }
        assertThat(tag).contains("     * Ask<br>\n     * &#64;someone\n")
        val onTheField = api { q -> q.library({ l -> l.name() }, { f -> f.`$_hints` { it.description("Finds the name.") } }) }
        assertThat(onTheField).contains("     * Finds the name.\n")
    }

    @Test
    fun descriptionsInTheClasses() {
        val selected =
            LibraryCg()
                .query { q ->
                    q.library({ l ->
                        l
                            .name { f -> f.`$_hints` { it.description("Name on the door.") } }
                            .books({ b -> b.endCursor().`$_hints` { it.description("All the books.").classDescription("A page of books.") } }, { f ->
                                f.first { a -> a.`$_hints` { it.description("Size of the page.") } }
                            })
                            .`$_hints` { it.className("Named").classDescription("A place with books.").interfaceName("Place", "What has a name.") }
                    })
                    // The same class, described only once
                    q.library { l -> l.name().books { b -> b.endCursor() }.`$_hints` { it.alias("other").className("Named") } }
                    q.library { l -> l.name().`$_hints` { it.alias("third").interfaceName("Place") } }
                }.mutation { m ->
                    m.updateBook({ it.errors() }, { f ->
                        f.input { i -> i.title { t -> t.`$_hints` { it.description("The new title.") } }.`$_hints` { it.classDescription("What changes.") } }
                    })
                }.build()
        val files = generate(selected).associate { it.path to it.content }
        assertThat(files["a/A.java"]).contains("     * @param booksFirst Size of the page.\n")
        assertThat(files["m/Named.java"])
            .contains("/**\n * A place with books.\n */", "    /**\n     * Name on the door.\n     */\n    private String name;", "    /**\n     * All the books.\n     */")
        assertThat(files["m/BookConnection.java"]).contains("/**\n * A page of books.\n */")
        assertThat(files["m/Place.java"]).contains("/**\n * What has a name.\n */", "    /**\n     * Name on the door.\n     */\n    String getName();")
        assertThat(files["m/UpdateBookInput.java"]).contains("/**\n * What changes.\n */", "     * The new title.\n")
    }

    @Test
    fun descriptionsDoNotChangeTheClassNames() {
        val names = { description: String? ->
            val selected =
                LibraryCg()
                    .query { q -> q.library { l -> l.name { f -> f.`$_hints` { it.description(description) } }.`$_hints` { it.classDescription(description) } } }
                    .mutation { m -> m.updateBook({ it.errors() }, { f -> f.input { i -> i.`$_addAllFields`().title { t -> t.`$_hints` { it.description(description) } } } }) }
                    .build()
            generate(selected).map { it.path }
        }
        assertThat(names("Other")).isEqualTo(names(null)).contains("m/UpdateBookInput.java")
    }

    @Test
    fun differentDescriptions() {
        val twice = { first: (LibraryCgBuilder) -> Unit, second: (LibraryCgBuilder) -> Unit ->
            LibraryCg().query { q -> q.library(Consumer(first)).library { l -> second(l.`$_hints` { it.alias("other") }) } }.build()
        }
        assertRefused(
            twice({ l -> l.name().`$_hints` { it.classDescription("A") } }, { l -> l.name().`$_hints` { it.classDescription("B") } }),
            "The class 'Library' has two descriptions: 'A' and 'B'. Give one of them another name with \$_hints(h -> h.className(..))",
        )
        assertRefused(
            twice({ l -> l.name { f -> f.`$_hints` { it.description("A") } } }, { l -> l.name { f -> f.`$_hints` { it.description("B") } } }),
            "The field 'name' of the class 'Library' has two descriptions: 'A' and 'B'",
        )
        assertRefused(
            twice({ l -> l.name().`$_hints` { it.interfaceName("Place", "A") } }, { l -> l.name().`$_hints` { it.interfaceName("Place", "B") } }),
            "The interface 'Place' has two descriptions: 'A' and 'B'",
        )
        assertRefused(
            twice({ l -> l.name().`$_hints` { it.interfaceName("com.foo.Place", "A") } }, { l -> l.name() }),
            "The interface 'com.foo.Place' is not generated, it can not have a description",
        )
    }

    @Test
    fun correctedScalar() {
        val scalars = { selection: (MagazineCgBuilder) -> Unit ->
            val files = generate(LibraryCg().query { q -> q.search { s -> s.`$_onMagazine`(Consumer(selection)) } }.build())
            files
                .single { it.path == "m/Magazine.java" }
                .content
                .lines()
                .single { it.contains("private") }
                .trim()
        }
        val corrected = "private DateTime printedAt;"
        assertThat(scalars { it.printedAt() }).isEqualTo(corrected)
        assertThat(scalars { it.printedAt { f -> f.`$_hints` { h -> h.alias("printedAt") } } }).isEqualTo(corrected)
        assertThat(scalars { it.printedAt { f -> f.`$_hints` { h -> h.scalar("String") } } }).isEqualTo("private String printedAt;")
        // Selected twice with the same scalar
        val all = generate(LibraryCg().query { q -> q.search { s -> s.`$_onMagazine` { it.`$_addAllFields`().printedAt() } } }.build())
        assertThat(all.single { it.path == "m/Magazine.java" }.content).contains(corrected)
    }

    @Test
    fun numberedClasses() {
        val selected =
            LibraryCg()
                .query { q ->
                    q.nodes { n -> n.`$_onBook` { b -> b.title().author { a -> a.name() } } }
                    q.search { s -> s.`$_onAuthor` { a -> a.id() }.`$_onBook` { b -> b.title() } }
                    q.library { l -> l.books { b -> b.nodes { n -> n.title().author { a -> a.name().`$_hints` { it.interfaceName("Magazine") } } } } }
                }.build()
        val names = generate(selected).map { it.path.substringAfterLast('/').removeSuffix(".java") }
        // The same content gives the same class, the order of the queries gives the numbers
        assertThat(names).contains("Book", "Author", "Author2", "Book2").doesNotContain("Book3", "Author3")
    }

    @Test
    fun numberedClassesOfAnInterface() {
        val selected =
            LibraryCg()
                .query { q ->
                    q.library({ l -> l.name().`$_hints` { it.interfaceName("Library") } })
                    q.library({ l -> l.books { b -> b.endCursor() }.`$_hints` { it.alias("other").interfaceName("Library") } })
                }.build()
        val files = generate(selected).associate { it.path to it.content }
        assertThat(files).containsKeys("m/Library.java", "m/Library1.java", "m/Library2.java")
        assertThat(files["m/Library2.java"]).contains("public class Library2 implements Library {")
    }

    @Test
    fun sameClassNameWithOtherFields() {
        val selected = LibraryCg().query { q -> q.library { l -> l.name().books { b -> b.nodes { n -> n.title().author { a -> a.name().books { c -> c.endCursor().`$_hints` { it.className("Books") } } } }.`$_hints` { it.className("Books") } } } }.build()
        assertRefused(
            selected,
            "The class 'Books' would have different fields: [endCursor] for 'library.books.nodes.author.books' and [nodes:Book] for 'library.books'. " +
                "Give one of them another name with \$_hints(h -> h.className(..))",
        )
    }

    @Test
    fun wrongNames() {
        assertRefused(LibraryCg().query { q -> q.library { l -> l.name().`$_hints` { it.className("A").interfaceName("A") } } }.build(), "The names [A] are used for a class and for an interface")
        assertRefused(
            LibraryCg().query { q -> q.library { l -> l.name { f -> f.`$_hints` { it.scalar("Book") } } } }.build(),
            "'Book' is not a scalar, in the hint of 'library.name'",
        )
    }

    @Test
    fun severalInputsWithoutInterface() {
        val selected = LibraryCg().mutation { m -> m.updateBook({ it.errors() }, { f -> f.input { i -> i.details { d -> d.pages() }.details { d -> d.language() } } }) }.build()
        assertRefused(selected, "'updateBook(input).details' is selected 2 times: give all of them one common interface with \$_hints(h -> h.interfaceName(..))")
    }

    @Test
    fun sameOperationName() {
        assertThatThrownBy { LibraryCg().query { q -> q.library { it.name() }.library { l -> l.books { it.endCursor() } } } }
            .hasMessage("'library' is selected twice in 'Query', give one of them a name with \$_hints(h -> h.alias(..))")
    }

    @Test
    fun emptySelections() {
        assertRefused(LibraryCg().query { q -> q.library { } }.build(), "Select at least one field in 'library'")
        assertRefused(LibraryCg().query { q -> q.search { } }.build(), "Select at least one type in 'search': [Book, Author, Magazine]")
        assertRefused(LibraryCg().build(), "Nothing is selected")
    }

    @Test
    fun sameVariableName() {
        val selected = LibraryCg().query { q -> q.library({ l -> l.books({ it.endCursor() }, { f -> f.first { a -> a.`$_hints` { it.parameterName("name") } } }) }) }.build()
        assertThatThrownBy { DocumentGenerator(LibrarySchema.schema).generate(selected) }
            .hasMessage("The arguments of 'library' and 'library.books' have the same name 'name'. Give another name with \$_hints(h -> h.parameterName(..))")
    }

    @Test
    fun differentArgumentsInTwoTypes() {
        val selected =
            LibraryCg()
                .query { q ->
                    q.search { s ->
                        s.`$_onAuthor` { a -> a.books({ it.endCursor() }, { it.first() }) }.`$_onBook` { b -> b.reviews { r -> r.`$_hints` { it.alias("books") } } }
                    }
                }.build()
        assertThatThrownBy { SmallRyeClientGenerator(LibrarySchema.schema, "a", "A", "m").generate(selected) }.hasMessageContaining("has different arguments in several types")
    }

    private fun generate(selected: SelectedOperations) = SmallRyeClientGenerator(LibrarySchema.schema, "a", "A", "m").generate(selected)

    private fun assertRefused(
        selected: SelectedOperations,
        message: String,
    ) {
        assertThatThrownBy { generate(selected) }.hasMessage(message)
    }

    private companion object {
        val EXAMPLE: Path = Path.of("../examples/countries")
        val QUARKUS_EXAMPLE: Path = Path.of("../examples/countries-quarkus")
        val SPRING_EXAMPLE: Path = Path.of("../examples/countries-spring")
        val SOURCE_FOLDER: Path = Path.of("src/clients/java")
    }
}
