package mapped.api;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.graphql.client.GraphQlClient;

import mapped.model.BookFilter;
import mapped.model.Node;
import mapped.model.SearchResult;

public class MappedClient {

    private static final String NODES = """
            query nodes($ids: [ID!]!) {
                nodes(ids: $ids) {
                    createdAt
                }
            }
            """;

    private static final String SEARCH = """
            query search($filter: BookFilter) {
                search(filter: $filter) {
                    __typename
                    ... on Book {
                        createdAt
                    }
                }
            }
            """;

    private final GraphQlClient client;

    public MappedClient(GraphQlClient client) {
        this.client = client;
    }

    public List<Node> nodes(List<String> ids) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("ids", ids);
        return this.client.document(NODES)
                .variables(variables)
                .retrieveSync("nodes")
                .toEntityList(Node.class);
    }

    public List<SearchResult> search(BookFilter filter) {
        Map<String, Object> variables = new LinkedHashMap<>();
        if (filter != null) {
            variables.put("filter", filter);
        }
        return this.client.document(SEARCH)
                .variables(variables)
                .retrieveSync("search")
                .toEntityList(SearchResult.class);
    }
}
