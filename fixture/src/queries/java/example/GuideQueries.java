package example;

import fr.jmini.gqlcg.query.SelectedOperations;
import superheroes.builder.CityCgBuilder;
import superheroes.builder.SuperheroCgBuilder;
import superheroes.builder.SuperheroesCg;

/** The examples of the page about the queries. */
public class GuideQueries {

    public static SelectedOperations select() {
        // tag::reuse[]
        // A selection can be used several times: here it gives one class
        CityCgBuilder city = new CityCgBuilder()
                .$_addAllFields()
                .$_hints(h -> h.className("SimpleCity")
                        .interfaceName("City"));
        SuperheroCgBuilder hero = new SuperheroCgBuilder()
                .$_addAllFields()
                .city(city)
                .abilities(a -> a
                        .$_onAttribute(t -> t.name()
                                .rating())
                        .$_onSuperpower(t -> t.name()));
        // end::reuse[]

        return new SuperheroesCg()
                .query(q -> q
                        // tag::cycle[]
                        // The city contains superheroes which do not contain their city: the query ends
                        .allCities(c -> c
                                .$_addAllFields()
                                .superheroes(s -> s
                                        .name()
                                        .$_hints(h -> h.className("Resident")))
                                .$_hints(h -> h.className("CityWithResidents")
                                        .interfaceName("City")))
                        // end::cycle[]
                        // tag::argument[]
                        .city(city, f -> f.cityId(a -> a.$_hints(h -> h.parameterName("id"))))
                        // end::argument[]
                        .allSuperheroes(hero)
                        .superhero(hero)
                        // tag::alias[]
                        // The same query with less fields is another method
                        .allSuperheroes(s -> s
                                .name()
                                .abilities(a -> a
                                        .$_onSuperpower(t -> t.name())
                                        .$_hints(h -> h.alias("powers")
                                                .className("Power")))
                                .$_hints(h -> h.alias("superheroesWithPowers"))))
                // end::alias[]
                .mutation(m -> m
                        // The class of the result is the one of allCities, it has the same content
                        .createSuperhero(s -> s
                                .name()
                                .$_hints(h -> h.className("Resident")), f -> f.superhero()))
                .build();
    }

    /** The example of the page "Why builders", a shorter version of the queries above. */
    public static SelectedOperations selectTwoCities() {
        return new SuperheroesCg()
                .query(q -> q
                        // tag::cities[]
                        .city(c -> c.name()
                                .$_hints(h -> h.className("SimpleCity")
                                        .interfaceName("City")))
                        .allCities(c -> c.name()
                                .superheroes(s -> s.name())
                                .$_hints(h -> h.className("CityWithResidents")
                                        .interfaceName("City")))
                // end::cities[]
                )
                .build();
    }
}
