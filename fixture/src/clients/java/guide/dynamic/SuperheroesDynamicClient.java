package guide.dynamic;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import io.smallrye.graphql.client.Response;
import io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClient;

public class SuperheroesDynamicClient {

    private static final String ALL_CITIES = """
            query allCities {
                allCities {
                    name
                    symbol
                    superheroes {
                        name
                    }
                }
            }
            """;

    private static final String CITY = """
            query city($id: Int!) {
                city(cityId: $id) {
                    name
                    symbol
                }
            }
            """;

    private static final String ALL_SUPERHEROES = """
            query allSuperheroes {
                allSuperheroes {
                    gender
                    name
                    city {
                        name
                        symbol
                    }
                    abilities {
                        __typename
                        ... on Attribute {
                            name
                            rating
                        }
                        ... on Superpower {
                            name
                        }
                    }
                }
            }
            """;

    private static final String SUPERHERO = """
            query superhero($heroId: Int!) {
                superhero(heroId: $heroId) {
                    gender
                    name
                    city {
                        name
                        symbol
                    }
                    abilities {
                        __typename
                        ... on Attribute {
                            name
                            rating
                        }
                        ... on Superpower {
                            name
                        }
                    }
                }
            }
            """;

    private static final String SUPERHEROES_WITH_POWERS = """
            query superheroesWithPowers {
                superheroesWithPowers: allSuperheroes {
                    name
                    powers: abilities {
                        __typename
                        ... on Superpower {
                            name
                        }
                    }
                }
            }
            """;

    private static final String CREATE_SUPERHERO = """
            mutation createSuperhero($superhero: SuperheroInput) {
                createSuperhero(superhero: $superhero) {
                    name
                }
            }
            """;

    private final DynamicGraphQLClient client;

    public SuperheroesDynamicClient(DynamicGraphQLClient client) {
        this.client = client;
    }

    public Response allCities() throws ExecutionException, InterruptedException {
        return client.executeSync(ALL_CITIES);
    }

    public Response city(Integer id) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("id", id);
        return client.executeSync(CITY, variables);
    }

    public Response allSuperheroes() throws ExecutionException, InterruptedException {
        return client.executeSync(ALL_SUPERHEROES);
    }

    public Response superhero(Integer heroId) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("heroId", heroId);
        return client.executeSync(SUPERHERO, variables);
    }

    public Response superheroesWithPowers() throws ExecutionException, InterruptedException {
        return client.executeSync(SUPERHEROES_WITH_POWERS);
    }

    public Response createSuperhero(Map<String, Object> superhero) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        if (superhero != null) {
            variables.put("superhero", superhero);
        }
        return client.executeSync(CREATE_SUPERHERO, variables);
    }
}
