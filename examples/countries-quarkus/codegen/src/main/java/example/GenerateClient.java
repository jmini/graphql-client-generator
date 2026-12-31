package example;

import java.io.IOException;
import java.nio.file.Path;

import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gqlcg.client.SmallRyeClientGenerator;
import fr.jmini.gqlcg.schema.Schemas;

public class GenerateClient {

    public static void main(String[] args) throws IOException {
        Schema schema = Schemas.read(Path.of("codegen/countries-graphqlschema.json"));

        SmallRyeClientGenerator generator = new SmallRyeClientGenerator(schema,
                "countries.api", "CountriesClientApi", // the interface of the client
                "countries.model", // the package of the other classes
                "countries"); // the name of the client in application.properties

        System.out.println(generator.generateTo(Path.of("app/src/main/java"), CountriesQueries.select()));
    }
}
