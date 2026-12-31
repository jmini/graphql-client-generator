package fr.jmini.gqlcg.schema

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatIllegalArgumentException
import org.junit.jupiter.api.Test

class SchemasTest {
    @Test
    fun readResource() {
        assertThat(Schemas.readResource(javaClass, "/simple-graphqlschema.json").types).isNotEmpty()
        assertThatIllegalArgumentException()
            .isThrownBy { Schemas.readResource(javaClass, "/other.json") }
            .withMessage("No resource '/other.json' next to fr.jmini.gqlcg.schema.SchemasTest")
    }
}
