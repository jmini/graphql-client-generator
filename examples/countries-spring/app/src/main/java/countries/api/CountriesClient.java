package countries.api;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.graphql.client.GraphQlClient;

import countries.model.Continent;
import countries.model.Country;

public class CountriesClient {

    private static final String CONTINENTS = """
            query continents {
                continents {
                    code
                    name
                }
            }
            """;

    private static final String COUNTRY = """
            query country($code: ID!) {
                country(code: $code) {
                    name
                    capital
                    continent {
                        code
                        name
                    }
                    languages {
                        name
                    }
                }
            }
            """;

    private final GraphQlClient client;

    public CountriesClient(GraphQlClient client) {
        this.client = client;
    }

    public List<Continent> continents() {
        return this.client.document(CONTINENTS)
                .retrieveSync("continents")
                .toEntityList(Continent.class);
    }

    public Country country(String code) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("code", code);
        return this.client.document(COUNTRY)
                .variables(variables)
                .retrieveSync("country")
                .toEntity(Country.class);
    }
}
