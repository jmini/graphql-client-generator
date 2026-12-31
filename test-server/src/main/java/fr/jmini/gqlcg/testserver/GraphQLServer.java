package fr.jmini.gqlcg.testserver;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import graphql.ExecutionInput;
import graphql.GraphQL;
import graphql.Scalars;
import graphql.introspection.IntrospectionResultToSchema;
import graphql.schema.DataFetcher;
import graphql.schema.GraphQLScalarType;
import graphql.schema.TypeResolver;
import graphql.schema.idl.InterfaceWiringEnvironment;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.ScalarInfo;
import graphql.schema.idl.ScalarWiringEnvironment;
import graphql.schema.idl.SchemaGenerator;
import graphql.schema.idl.SchemaParser;
import graphql.schema.idl.TypeDefinitionRegistry;
import graphql.schema.idl.UnionWiringEnvironment;
import graphql.schema.idl.WiringFactory;

/** Validates and executes the queries. The values are maps, their type is in <code>type</code>. */
public class GraphQLServer implements AutoCloseable {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final List<String> queries = new ArrayList<>();
    private final List<Map<String, Object>> variables = new ArrayList<>();
    private final GraphQL graphQL;
    private final HttpServer server;

    private GraphQLServer(TypeDefinitionRegistry schema, Map<String, DataFetcher<?>> operations) throws IOException {
        RuntimeWiring wiring = RuntimeWiring.newRuntimeWiring()
                .wiringFactory(new MapWiring())
                .type("Query", t -> t.dataFetchers(operations(operations, "Query.")))
                .type("Mutation", t -> t.dataFetchers(operations(operations, "Mutation.")))
                .build();
        graphQL = GraphQL.newGraphQL(new SchemaGenerator().makeExecutableSchema(schema, wiring))
                .build();
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/graphql", this::handle);
        server.start();
    }

    /**
     * @param introspection
     *            response of the introspection query
     * @param operations
     *            for example <code>Query.city</code>
     */
    @SuppressWarnings("unchecked")
    public static GraphQLServer ofIntrospection(Path introspection, Map<String, DataFetcher<?>> operations) throws IOException {
        Map<String, Object> schema = MAPPER.readValue(Files.readString(introspection), Map.class);
        return new GraphQLServer(new SchemaParser().buildRegistry(new IntrospectionResultToSchema().createSchemaDefinition(schema)), operations);
    }

    /**
     * @param schema
     *            in the schema definition language, as resource
     */
    public static GraphQLServer ofSchema(String schema, Map<String, DataFetcher<?>> operations) throws IOException {
        return new GraphQLServer(new SchemaParser().parse(resource(schema)), operations);
    }

    public URI uri() {
        return URI.create("http://" + server.getAddress()
                .getHostString() + ":"
                + server.getAddress()
                        .getPort()
                + "/graphql");
    }

    public String lastQuery() {
        return queries.get(queries.size() - 1);
    }

    public Map<String, Object> lastVariables() {
        return variables.get(variables.size() - 1);
    }

    @Override
    public void close() {
        server.stop(0);
    }

    @SuppressWarnings("unchecked")
    private void handle(HttpExchange exchange) throws IOException {
        Map<String, Object> request = MAPPER.readValue(exchange.getRequestBody(), Map.class);
        queries.add((String) request.get("query"));
        variables.add((Map<String, Object>) request.getOrDefault("variables", Map.of()));
        byte[] response = MAPPER.writeValueAsBytes(graphQL.execute(ExecutionInput.newExecutionInput(lastQuery())
                .variables(lastVariables())
                .build())
                .toSpecification());
        exchange.getResponseHeaders()
                .add("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, response.length);
        exchange.getResponseBody()
                .write(response);
        exchange.close();
    }

    @SuppressWarnings("rawtypes")
    private static Map<String, DataFetcher> operations(Map<String, DataFetcher<?>> operations, String prefix) {
        Map<String, DataFetcher> result = new HashMap<>();
        operations.forEach((name, fetcher) -> {
            if (name.startsWith(prefix)) {
                result.put(name.substring(prefix.length()), fetcher);
            }
        });
        return result;
    }

    private static String resource(String name) throws IOException {
        try (InputStream stream = Objects.requireNonNull(GraphQLServer.class.getResourceAsStream("/" + name), name)) {
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static class MapWiring implements WiringFactory {

        private static final TypeResolver TYPE = env -> env.getSchema()
                .getObjectType((String) env.<Map<String, Object>>getObject()
                        .get("type"));

        @Override
        public boolean providesTypeResolver(InterfaceWiringEnvironment environment) {
            return true;
        }

        @Override
        public TypeResolver getTypeResolver(InterfaceWiringEnvironment environment) {
            return TYPE;
        }

        @Override
        public boolean providesTypeResolver(UnionWiringEnvironment environment) {
            return true;
        }

        @Override
        public TypeResolver getTypeResolver(UnionWiringEnvironment environment) {
            return TYPE;
        }

        /** The custom scalars are strings. */
        @Override
        public boolean providesScalar(ScalarWiringEnvironment environment) {
            return !ScalarInfo.isGraphqlSpecifiedScalar(environment.getScalarTypeDefinition()
                    .getName());
        }

        @Override
        public GraphQLScalarType getScalar(ScalarWiringEnvironment environment) {
            return GraphQLScalarType.newScalar()
                    .name(environment.getScalarTypeDefinition()
                            .getName())
                    .coercing(Scalars.GraphQLString.getCoercing())
                    .build();
        }
    }
}
