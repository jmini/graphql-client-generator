package example;

import countries.builder.CountriesCg;
import fr.jmini.gqlcg.query.SelectedOperations;

public class CountriesQueries {

    public static SelectedOperations select() {
        return new CountriesCg()
                .query(q -> q
                        .continents(c -> c
                                .code()
                                .name())
                        .country(c -> c
                                .name()
                                .capital()
                                .continent(t -> t
                                        .code()
                                        .name())
                                .languages(l -> l
                                        .name())))
                .build();
    }
}
