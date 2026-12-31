package example

import fr.jmini.genovify.testing.GeneratedFiles
import fr.jmini.gqlcg.builder.BuilderGenerator
import fr.jmini.gqlcg.schema.Schemas
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import java.nio.file.Path

class GenerateBuildersTest {
    @Test
    fun library() {
        val generator = BuilderGenerator(LibrarySchema.schema, "library.builder", "LibraryCg", mapOf("Magazine.printedAt" to "DateTime"))
        GeneratedFiles.assertFolderUpToDate(SOURCE_FOLDER, "library/builder", generator.generate())
    }

    @Test
    fun superheroes() {
        val schema = Schemas.read(Path.of("src/generateBuilders/resources/superheroes-graphqlschema.json"))
        GeneratedFiles.assertFolderUpToDate(SOURCE_FOLDER, "superheroes/builder", BuilderGenerator(schema, "superheroes.builder", "SuperheroesCg").generate())
    }

    /** The same builders as in the user guide. */
    @Test
    fun countriesExample() {
        val schema = Schemas.read(EXAMPLE.resolve("countries-graphqlschema.json"))
        GeneratedFiles.assertFolderUpToDate(EXAMPLE.resolve("src/main/java"), "countries/builder", BuilderGenerator(schema, "countries.builder", "CountriesCg").generate())
    }

    @Test
    fun countriesQuarkusExample() {
        val schema = Schemas.read(QUARKUS_EXAMPLE.resolve("countries-graphqlschema.json"))
        GeneratedFiles.assertFolderUpToDate(QUARKUS_EXAMPLE.resolve("src/main/java"), "countries/builder", BuilderGenerator(schema, "countries.builder", "CountriesCg").generate())
    }

    @Test
    fun countriesSpringExample() {
        val schema = Schemas.read(SPRING_EXAMPLE.resolve("countries-graphqlschema.json"))
        GeneratedFiles.assertFolderUpToDate(SPRING_EXAMPLE.resolve("src/main/java"), "countries/builder", BuilderGenerator(schema, "countries.builder", "CountriesCg").generate())
    }

    @Test
    fun otherUseOfTheDeprecation() {
        val book = { isDeprecation: (String) -> Boolean ->
            BuilderGenerator(LibrarySchema.schema, "library.builder", "LibraryCg", isDeprecation = isDeprecation).generate().single { it.path.endsWith("/BookCgBuilder.java") }.content
        }
        assertThat(book { it == "Use title" }).contains("@Deprecated", "@deprecated Use title")
        val withoutDeprecation = book { it != "Use title" }
        assertThat(withoutDeprecation).doesNotContain("@Deprecated").doesNotContain("@deprecated").contains("public BookCgBuilder oldTitle()")
        // It can still disappear: not selected with the others
        assertThat(withoutDeprecation.substringAfter("_addAllFields").substringBefore("return")).contains("\"title\"").doesNotContain("\"oldTitle\"")
    }

    @Test
    fun wrongCorrections() {
        val corrections = mapOf("Magazine.createdAt" to "DateTime", "Magazine.date" to "DateTime", "Book.author" to "ID", "Book.title" to "Title", "Book" to "ID")
        assertThatThrownBy { BuilderGenerator(LibrarySchema.schema, "library.builder", "LibraryCg", corrections).generate() }
            .hasMessage(
                """
                'Magazine.createdAt' is already a DateTime in the schema, remove the correction
                'Magazine.date' is not a field of the schema
                'Book.author' is not a scalar
                'Title' is not a scalar of the schema, in the correction of 'Book.title'
                'Book' is not a field of the schema
                """.trimIndent(),
            )
    }

    private companion object {
        val EXAMPLE: Path = Path.of("../examples/countries/codegen")
        val QUARKUS_EXAMPLE: Path = Path.of("../examples/countries-quarkus/codegen")
        val SPRING_EXAMPLE: Path = Path.of("../examples/countries-spring/codegen")
        val SOURCE_FOLDER: Path = Path.of("src/builders/java")
    }
}
