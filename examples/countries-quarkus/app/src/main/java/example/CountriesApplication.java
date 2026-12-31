package example;

import countries.api.CountriesClientApi;
import countries.model.Continent;
import countries.model.Country;
import countries.model.Language;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class CountriesApplication implements QuarkusApplication {

    // tag::inject[]
    @Inject
    CountriesClientApi client;
    // end::inject[]

    @Override
    public int run(String... args) {
        for (Continent continent : client.continents()) {
            System.out.println(continent.getCode() + " " + continent.getName());
        }

        Country country = client.country("CH");
        System.out.println(country.getCapital() + " is the capital of " + country.getName() + ", in " + country.getContinent()
                .getName());
        for (Language language : country.getLanguages()) {
            System.out.println("- " + language.getName());
        }
        return 0;
    }
}
