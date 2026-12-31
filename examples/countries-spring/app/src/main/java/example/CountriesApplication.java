package example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import countries.api.CountriesClient;
import countries.model.Continent;
import countries.model.Country;
import countries.model.Language;

@SpringBootApplication
public class CountriesApplication implements CommandLineRunner {

    private final CountriesClient client;

    public CountriesApplication(CountriesClient client) {
        this.client = client;
    }

    public static void main(String[] args) {
        SpringApplication.run(CountriesApplication.class, args);
    }

    @Override
    public void run(String... args) {
        for (Continent continent : client.continents()) {
            System.out.println(continent.getCode() + " " + continent.getName());
        }

        Country country = client.country("CH");
        System.out.println(country.getCapital() + " is the capital of " + country.getName() + ", in " + country.getContinent()
                .getName());
        for (Language language : country.getLanguages()) {
            System.out.println("- " + language.getName());
        }
    }
}
