package guide.api;

import java.util.List;

import org.eclipse.microprofile.graphql.Mutation;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.NonNull;
import org.eclipse.microprofile.graphql.Query;

import guide.model.CityWithResidents;
import guide.model.Resident;
import guide.model.SimpleCity;
import guide.model.Superhero;
import guide.model.Superhero2;
import guide.model.SuperheroInput;
import io.smallrye.graphql.client.typesafe.api.GraphQLClientApi;

@GraphQLClientApi(configKey = "superheroes")
public interface SuperheroesClientApi {

    /**
     * Get all cities.
     */
    @Query("allCities")
    List<CityWithResidents> allCities();

    /**
     * Get a City.
     */
    @Query("city")
    SimpleCity city(@Name("cityId") @NonNull Integer id);

    /**
     * Get all superheroes.
     */
    @Query("allSuperheroes")
    List<Superhero> allSuperheroes();

    /**
     * Get a super hero.
     */
    @Query("superhero")
    Superhero superhero(@Name("heroId") @NonNull Integer heroId);

    /**
     * Get all superheroes.
     */
    @Query("allSuperheroes")
    List<Superhero2> superheroesWithPowers();

    @Mutation("createSuperhero")
    Resident createSuperhero(@Name("superhero") SuperheroInput superhero);
}
