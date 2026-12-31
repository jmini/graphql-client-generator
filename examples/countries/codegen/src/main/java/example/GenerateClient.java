///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 17+
//DEPS fr.jmini.graphql-client-generator:graphql-client-generator:1.0.0
//SOURCES CountriesQueries.java
//SOURCES ../countries/builder/?*.java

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
                "countries.model"); // the package of the other classes

        System.out.println(generator.generateTo(Path.of("app/src/main/java"), CountriesQueries.select()));
    }
}
