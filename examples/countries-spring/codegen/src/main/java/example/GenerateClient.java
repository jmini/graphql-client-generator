package example;

import java.io.IOException;
import java.nio.file.Path;

import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gqlcg.client.SpringClientGenerator;
import fr.jmini.gqlcg.schema.Schemas;

public class GenerateClient {

    public static void main(String[] args) throws IOException {
        Schema schema = Schemas.read(Path.of("codegen/countries-graphqlschema.json"));

        SpringClientGenerator generator = new SpringClientGenerator(schema,
                "countries.api", "CountriesClient", // the class of the client
                "countries.model"); // the package of the other classes

        System.out.println(generator.generateTo(Path.of("app/src/main/java"), CountriesQueries.select()));
    }
}
