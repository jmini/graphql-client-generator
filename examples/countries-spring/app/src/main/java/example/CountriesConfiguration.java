package example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.client.HttpSyncGraphQlClient;
import org.springframework.web.client.RestClient;

import countries.api.CountriesClient;

@Configuration
public class CountriesConfiguration {

    @Bean
    CountriesClient countriesClient(RestClient.Builder builder, @Value("${countries.url}") String url) {
        RestClient restClient = builder.baseUrl(url)
                .build();
        return new CountriesClient(HttpSyncGraphQlClient.create(restClient));
    }
}
