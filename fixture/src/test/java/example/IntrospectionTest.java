package example;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gql.schema.model.Type;
import fr.jmini.gqlcg.schema.Schemas;
import fr.jmini.gqlcg.testserver.GraphQLServer;

class IntrospectionTest {

    private static final Path SCHEMA = Path.of("src/generateBuilders/resources/superheroes-graphqlschema.json");

    @Test
    void sameSchemaAsTheFile() throws Exception {
        Schema expected = Schemas.read(SCHEMA);
        try (GraphQLServer server = GraphQLServer.ofIntrospection(SCHEMA, Map.of())) {
            Schema schema = Schemas.parse(Schemas.introspect(server.uri()));
            assertThat(typeNames(schema)).containsAll(typeNames(expected));
            assertThat(schema.getQueryType()
                    .getName()).isEqualTo("Query");
        }
    }

    private static List<String> typeNames(Schema schema) {
        return schema.getTypes()
                .stream()
                .map(Type::getName)
                .toList();
    }
}
