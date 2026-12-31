package fr.jmini.gqlcg.schema

import fixture.schema.SimpleSchemaData
import fixture.schema.SuperheroesSchemaData
import fixture.schema.SuperheroesSplittedSchemaData
import fr.jmini.genovify.testing.GeneratedFiles
import fr.jmini.gql.schema.model.Schema
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.nio.file.Path

class SchemaDataGeneratorTest {
    @Test
    fun simple() = check("simple", "SimpleSchemaData", SimpleSchemaData.createSchema())

    @Test
    fun superheroes() = check("superheroes", "SuperheroesSchemaData", SuperheroesSchemaData.createSchema())

    @Test
    fun splitMethods() = check("superheroes", "SuperheroesSplittedSchemaData", SuperheroesSplittedSchemaData.create(), splitMethods = true)

    /** @param created by the generated class: gives the same code again */
    private fun check(
        json: String,
        className: String,
        created: Schema,
        splitMethods: Boolean = false,
    ) {
        val schema = Schemas.read(Path.of("src/test/resources/$json-graphqlschema.json"))
        val file = SchemaDataGenerator(schema, "fixture.schema", className, splitMethods).generate()
        GeneratedFiles.assertUpToDate(Path.of("src/test/java"), file)
        assertThat(SchemaDataGenerator(created, "fixture.schema", className, splitMethods).generate().content).isEqualTo(file.content)
    }
}
