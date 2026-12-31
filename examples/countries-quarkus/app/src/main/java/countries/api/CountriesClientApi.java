package countries.api;

import java.util.List;

import org.eclipse.microprofile.graphql.Id;
import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.NonNull;
import org.eclipse.microprofile.graphql.Query;

import countries.model.Continent;
import countries.model.Country;
import io.smallrye.graphql.client.typesafe.api.GraphQLClientApi;

@GraphQLClientApi(configKey = "countries")
public interface CountriesClientApi {

    @Query("continents")
    List<Continent> continents();

    @Query("country")
    Country country(@Name("code") @NonNull @Id String code);
}
