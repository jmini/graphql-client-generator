package example;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import countries.api.CountriesClientApi;
import countries.model.Continent;
import countries.model.Country;
import countries.model.Language;
import fr.jmini.gqlcg.testserver.GraphQLServer;
import io.smallrye.graphql.client.typesafe.api.TypesafeGraphQLClientBuilder;

/** The client of the user guide. */
class CountriesClientTest {

    @Test
    void queries() throws Exception {
        Map<String, Object> continent = Map.of("code", "EU", "name", "Europe");
        Map<String, Object> country = Map.of("name", "Switzerland", "capital", "Bern", "continent", continent, "languages", List.of(Map.of("name", "German")));
        try (GraphQLServer server = GraphQLServer.ofIntrospection(Path.of("../examples/countries/codegen/countries-graphqlschema.json"), Map.of(
                "Query.continents", env -> List.of(continent),
                "Query.country", env -> env.getArgument("code")
                        .equals("CH") ? country : null))) {
            CountriesClientApi client = TypesafeGraphQLClientBuilder.newBuilder()
                    .endpoint(server.uri())
                    .build(CountriesClientApi.class);
            Continent europe = new Continent().setCode("EU")
                    .setName("Europe");
            assertThat(client.continents()).containsExactly(europe);
            assertThat(client.country("CH")).isEqualTo(new Country().setName("Switzerland")
                    .setCapital("Bern")
                    .setContinent(europe)
                    .setLanguages(List.of(new Language().setName("German"))));
            assertThat(client.country("XX")).isNull();
        }
    }
}
