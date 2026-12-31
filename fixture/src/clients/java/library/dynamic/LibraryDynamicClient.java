package library.dynamic;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import io.smallrye.graphql.client.Response;
import io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClient;

public class LibraryDynamicClient {

    private static final String NODE = """
            query node($id: ID!) {
                node(id: $id) {
                    __typename
                    id
                    createdAt
                    ... on Book {
                        title
                    }
                }
            }
            """;

    private static final String NODES = """
            query nodes($ids: [ID!]!, $first: Int) {
                nodes(ids: $ids, first: $first) {
                    id
                }
            }
            """;

    private static final String LIBRARY = """
            query library($name: String!, $pageSize: Int, $booksAfter: String, $booksFilter: BookFilter, $reviewsMinimum: Int!, $reviewsLanguage: String!, $frenchReviewsLanguage: String!) {
                library(name: $name) {
                    name
                    books(first: $pageSize, after: $booksAfter, filter: $booksFilter) {
                        endCursor
                        nodes {
                            title
                            class
                            rating
                            author {
                                name
                            }
                            reviews(minimum: $reviewsMinimum, language: $reviewsLanguage)
                            frenchReviews: reviews(language: $frenchReviewsLanguage)
                        }
                    }
                }
            }
            """;

    private static final String LIBRARY_WITH_DATES = """
            query libraryWithDates($name: String!, $booksFilter: BookFilter) {
                libraryWithDates: library(name: $name) {
                    name
                    books(filter: $booksFilter) {
                        nodes {
                            title
                            publishedAt
                        }
                    }
                }
            }
            """;

    private static final String LIBRARY_WITH_TITLES = """
            query libraryWithTitles($name: String!, $booksFirst: Int!) {
                libraryWithTitles: library(name: $name) {
                    books(first: $booksFirst) {
                        nodes {
                            title
                        }
                    }
                }
            }
            """;

    private static final String SEARCH = """
            query search($filter: BookFilter, $text: String) {
                search(filter: $filter, text: $text) {
                    __typename
                    ... on Book {
                        title
                    }
                    ... on Author {
                        name
                    }
                }
            }
            """;

    private static final String SHELVES = """
            query shelves($positions: [[Int!]!]!, $filter: ShelfFilter) {
                shelves(positions: $positions, filter: $filter) {
                    name
                    labels
                    openedAt
                    rows {
                        id
                        title
                    }
                }
            }
            """;

    private static final String SHELVES_WITH_TITLES = """
            query shelvesWithTitles($positions: [[Int!]!]!) {
                shelvesWithTitles: shelves(positions: $positions) {
                    rows {
                        title
                    }
                }
            }
            """;

    private static final String ADD_BOOK = """
            mutation addBook($input: AddBookInput!) {
                addBook(input: $input) {
                    errors
                    book {
                        id
                    }
                }
            }
            """;

    private static final String UPDATE_BOOK = """
            mutation updateBook($input: UpdateBookInput!) {
                updateBook(input: $input) {
                    errors
                }
            }
            """;

    private static final String RENAME_BOOK = """
            mutation renameBook($input: UpdateBookInput!) {
                renameBook: updateBook(input: $input) {
                    errors
                }
            }
            """;

    private static final String MOVE_BOOK = """
            mutation moveBook($change: UpdateBookInput!) {
                moveBook: updateBook(input: $change) {
                    errors
                }
            }
            """;

    private static final String CHANGE_DETAILS = """
            mutation changeDetails($input: UpdateBookInput!) {
                changeDetails: updateBook(input: $input) {
                    errors
                }
            }
            """;

    private final DynamicGraphQLClient client;

    public LibraryDynamicClient(DynamicGraphQLClient client) {
        this.client = client;
    }

    public Response node(String id) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("id", id);
        return client.executeSync(NODE, variables);
    }

    public Response nodes(List<String> ids, Integer first) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("ids", ids);
        if (first != null) {
            variables.put("first", first);
        }
        return client.executeSync(NODES, variables);
    }

    public Response library(String name, Integer pageSize, String booksAfter, Map<String, Object> booksFilter, Integer reviewsMinimum, String reviewsLanguage, String frenchReviewsLanguage) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("name", name);
        if (pageSize != null) {
            variables.put("pageSize", pageSize);
        }
        if (booksAfter != null) {
            variables.put("booksAfter", booksAfter);
        }
        if (booksFilter != null) {
            variables.put("booksFilter", booksFilter);
        }
        variables.put("reviewsMinimum", reviewsMinimum);
        variables.put("reviewsLanguage", reviewsLanguage);
        variables.put("frenchReviewsLanguage", frenchReviewsLanguage);
        return client.executeSync(LIBRARY, variables);
    }

    public Response libraryWithDates(String name, Map<String, Object> booksFilter) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("name", name);
        if (booksFilter != null) {
            variables.put("booksFilter", booksFilter);
        }
        return client.executeSync(LIBRARY_WITH_DATES, variables);
    }

    public Response libraryWithTitles(String name, Integer booksFirst) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("name", name);
        variables.put("booksFirst", booksFirst);
        return client.executeSync(LIBRARY_WITH_TITLES, variables);
    }

    public Response search(Map<String, Object> filter, String text) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        if (filter != null) {
            variables.put("filter", filter);
        }
        if (text != null) {
            variables.put("text", text);
        }
        return client.executeSync(SEARCH, variables);
    }

    public Response shelves(List<List<Integer>> positions, Map<String, Object> filter) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("positions", positions);
        if (filter != null) {
            variables.put("filter", filter);
        }
        return client.executeSync(SHELVES, variables);
    }

    public Response shelvesWithTitles(List<List<Integer>> positions) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("positions", positions);
        return client.executeSync(SHELVES_WITH_TITLES, variables);
    }

    public Response addBook(Map<String, Object> input) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("input", input);
        return client.executeSync(ADD_BOOK, variables);
    }

    public Response updateBook(Map<String, Object> input) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("input", input);
        return client.executeSync(UPDATE_BOOK, variables);
    }

    public Response renameBook(Map<String, Object> input) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("input", input);
        return client.executeSync(RENAME_BOOK, variables);
    }

    public Response moveBook(Map<String, Object> change) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("change", change);
        return client.executeSync(MOVE_BOOK, variables);
    }

    public Response changeDetails(Map<String, Object> input) throws ExecutionException, InterruptedException {
        Map<String, Object> variables = new HashMap<>();
        variables.put("input", input);
        return client.executeSync(CHANGE_DETAILS, variables);
    }
}
