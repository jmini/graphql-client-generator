package guide.api;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.graphql.client.GraphQlClient;

import guide.model.CityWithResidents;
import guide.model.Resident;
import guide.model.SimpleCity;
import guide.model.Superhero;
import guide.model.Superhero2;
import guide.model.SuperheroInput;

public class SuperheroesClient {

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

    private final GraphQlClient client;

    public SuperheroesClient(GraphQlClient client) {
        this.client = client;
    }

    /**
     * Get all cities.
     */
    public List<CityWithResidents> allCities() {
        return this.client.document(ALL_CITIES)
                .retrieveSync("allCities")
                .toEntityList(CityWithResidents.class);
    }

    /**
     * Get a City.
     */
    public SimpleCity city(Integer id) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("id", id);
        return this.client.document(CITY)
                .variables(variables)
                .retrieveSync("city")
                .toEntity(SimpleCity.class);
    }

    /**
     * Get all superheroes.
     */
    public List<Superhero> allSuperheroes() {
        return this.client.document(ALL_SUPERHEROES)
                .retrieveSync("allSuperheroes")
                .toEntityList(Superhero.class);
    }

    /**
     * Get a super hero.
     */
    public Superhero superhero(Integer heroId) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("heroId", heroId);
        return this.client.document(SUPERHERO)
                .variables(variables)
                .retrieveSync("superhero")
                .toEntity(Superhero.class);
    }

    /**
     * Get all superheroes.
     */
    public List<Superhero2> superheroesWithPowers() {
        return this.client.document(SUPERHEROES_WITH_POWERS)
                .retrieveSync("superheroesWithPowers")
                .toEntityList(Superhero2.class);
    }

    public Resident createSuperhero(SuperheroInput superhero) {
        Map<String, Object> variables = new LinkedHashMap<>();
        if (superhero != null) {
            variables.put("superhero", superhero);
        }
        return this.client.document(CREATE_SUPERHERO)
                .variables(variables)
                .retrieveSync("createSuperhero")
                .toEntity(Resident.class);
    }
}
