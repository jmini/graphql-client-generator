///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 17+
//COMPILE_OPTIONS -parameters
//DEPS io.smallrye:smallrye-graphql-client-implementation-vertx:2.18.6
//DEPS io.smallrye:smallrye-graphql-api:2.18.6
//SOURCES ../countries/api/?*.java
//SOURCES ../countries/model/?*.java

package example;

import countries.api.CountriesClientApi;
import countries.model.Continent;
import countries.model.Country;
import countries.model.Language;
import io.smallrye.graphql.client.typesafe.api.TypesafeGraphQLClientBuilder;

public class Main {

    public static void main(String[] args) {
        CountriesClientApi client = TypesafeGraphQLClientBuilder.newBuilder()
                .endpoint("https://countries.trevorblades.com/")
                .build(CountriesClientApi.class);

        for (Continent continent : client.continents()) {
            System.out.println(continent.getCode() + " " + continent.getName());
        }

        Country country = client.country("CH");
        System.out.println(country.getCapital() + " is the capital of " + country.getName() + ", in " + country.getContinent()
                .getName());
        for (Language language : country.getLanguages()) {
            System.out.println("- " + language.getName());
        }
        System.exit(0);
    }
}
