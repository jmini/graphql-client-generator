package example;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import fr.jmini.gqlcg.testserver.GraphQLServer;
import guide.api.SuperheroesClientApi;
import guide.dynamic.SuperheroesDynamicClient;
import guide.model.Attribute;
import guide.model.City;
import guide.model.CityInput;
import guide.model.CityWithResidents;
import guide.model.Gender;
import guide.model.Resident;
import guide.model.SimpleCity;
import guide.model.Superhero;
import guide.model.Superhero2;
import guide.model.SuperheroInput;
import guide.model.Superpower;
import io.smallrye.graphql.client.Response;
import io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClient;
import io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClientBuilder;
import io.smallrye.graphql.client.typesafe.api.TypesafeGraphQLClientBuilder;

class GuideClientTest {

    private static GraphQLServer server;
    private static SuperheroesClientApi client;

    @BeforeAll
    static void start() throws Exception {
        Map<String, Object> city = new HashMap<>(Map.of("name", "Gotham City", "symbol", "GTH"));
        Map<String, Object> hero = Map.of("name", "Batman", "gender", "MALE", "city", city, "abilities", List.of(
                Map.of("type", "Attribute", "name", "Strength", "rating", 40, "motivation", "Training"),
                Map.of("type", "Superpower", "name", "Money")));
        // As on the real server, the data is cyclic
        city.put("superheroes", List.of(hero));
        server = GraphQLServer.ofIntrospection(Path.of("src/generateBuilders/resources/superheroes-graphqlschema.json"), Map.of(
                "Query.allCities", env -> List.of(city),
                "Query.city", env -> env.getArgument("cityId")
                        .equals(1) ? city : null,
                "Query.allSuperheroes", env -> List.of(hero),
                "Query.superhero", env -> hero,
                "Mutation.createSuperhero", env -> env.getArgument("superhero")));
        client = TypesafeGraphQLClientBuilder.newBuilder()
                .endpoint(server.uri())
                .build(SuperheroesClientApi.class);
    }

    @AfterAll
    static void stop() {
        server.close();
    }

    @Test
    void cycle() {
        assertThat(client.allCities()).containsExactly(new CityWithResidents().setName("Gotham City")
                .setSymbol("GTH")
                .setSuperheroes(List.of(new Resident().setName("Batman"))));
        assertThat(server.lastQuery()).isEqualTo("query allCities { allCities {name symbol superheroes {name}} }");
    }

    @Test
    void argument() {
        assertThat(client.city(1)).isEqualTo(new SimpleCity().setName("Gotham City")
                .setSymbol("GTH"));
        assertThat(client.city(2)).isNull();
    }

    @Test
    void union() {
        Superhero batman = new Superhero().setName("Batman")
                .setGender(Gender.MALE)
                .setCity(new SimpleCity().setName("Gotham City")
                        .setSymbol("GTH"))
                .setAbilities(List.of(new Attribute().setName("Strength")
                        .setRating(40), new Superpower().setName("Money")));
        assertThat(client.superhero(1)).isEqualTo(batman);
        assertThat(client.allSuperheroes()).containsExactly(batman);
    }

    @Test
    void partOfAUnion() {
        List<Superhero2> heroes = client.superheroesWithPowers();
        assertThat(heroes.get(0)
                .getPowers()).hasSize(2)
                        .contains(new Superpower().setName("Money"));
        assertThat(server.lastQuery()).contains("powers:abilities{__typename ... on Attribute {typename:__typename} ... on Superpower {name}}");
    }

    @Test
    void mutation() {
        SuperheroInput input = new SuperheroInput().setName("Robin")
                .setGender(Gender.MALE)
                .setCity(new CityInput().setName("Gotham City"));
        assertThat(client.createSuperhero(input)).isEqualTo(new Resident().setName("Robin"));
        assertThat(server.lastVariables()).isEqualTo(Map.of("superhero", Map.of("name", "Robin", "gender", "MALE", "city", Map.of("name", "Gotham City"))));
    }

    // tag::interface[]
    @Test
    void sharedInterface() {
        List<City> cities = new ArrayList<>(client.allCities());
        cities.add(client.city(1));
        assertThat(cities).extracting(City::getSymbol)
                .containsExactly("GTH", "GTH");
    }
    // end::interface[]

    // tag::print[]
    void print(City city) {
        System.out.println(city.getName());
    }
    // end::print[]

    @Test
    void printCities() {
        // tag::list[]
        List<CityWithResidents> all = client.allCities();
        SimpleCity one = client.city(1);

        List<City> cities = new ArrayList<>(all);
        cities.add(one);
        cities.forEach(this::print);
        // end::list[]

        assertThat(all.get(0)
                .getSuperheroes()).containsExactly(new Resident().setName("Batman"));
    }

    @Test
    void dynamicClient() throws Exception {
        String url = server.uri()
                .toString();
        // tag::dynamic[]
        try (DynamicGraphQLClient dynamicClient = DynamicGraphQLClientBuilder.newBuilder()
                .url(url)
                .build()) {
            SuperheroesDynamicClient superheroes = new SuperheroesDynamicClient(dynamicClient);

            Response city = superheroes.city(1);
            String name = city.getData()
                    .getJsonObject("city")
                    .getString("name");

            Response robin = superheroes.createSuperhero(Map.of("name", "Robin"));
            // end::dynamic[]
            assertThat(name).isEqualTo("Gotham City");
            assertThat(robin.getData()
                    .getJsonObject("createSuperhero")
                    .getString("name")).isEqualTo("Robin");
            // tag::dynamic[]
        }
        // end::dynamic[]
    }
}
