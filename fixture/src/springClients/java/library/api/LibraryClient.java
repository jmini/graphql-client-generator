package library.api;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.graphql.client.GraphQlClient;

import library.model.AddBookInput;
import library.model.AddBookPayload;
import library.model.BookFilter;
import library.model.BookFilter2;
import library.model.ChangeDetailsInput;
import library.model.Library;
import library.model.Library2;
import library.model.Library3;
import library.model.Node;
import library.model.NodeId;
import library.model.RenameBookInput;
import library.model.SearchResult;
import library.model.Shelf;
import library.model.Shelf2;
import library.model.ShelfFilter;
import library.model.UpdateBookInput;
import library.model.UpdateBookInput2;
import library.model.UpdateBookPayload;

public class LibraryClient {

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

    private final GraphQlClient client;

    public LibraryClient(GraphQlClient client) {
        this.client = client;
    }

    /**
     * Find a node by its ID.
     */
    public Node node(String id) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("id", id);
        return this.client.document(NODE)
                .variables(variables)
                .retrieveSync("node")
                .toEntity(Node.class);
    }

    public List<NodeId> nodes(List<String> ids, Integer first) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("ids", ids);
        if (first != null) {
            variables.put("first", first);
        }
        return this.client.document(NODES)
                .variables(variables)
                .retrieveSync("nodes")
                .toEntityList(NodeId.class);
    }

    public Library library(String name, Integer pageSize, String booksAfter, BookFilter booksFilter, Integer reviewsMinimum, String reviewsLanguage, String frenchReviewsLanguage) {
        Map<String, Object> variables = new LinkedHashMap<>();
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
        return this.client.document(LIBRARY)
                .variables(variables)
                .retrieveSync("library")
                .toEntity(Library.class);
    }

    public Library2 libraryWithDates(String name, BookFilter2 booksFilter) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("name", name);
        if (booksFilter != null) {
            variables.put("booksFilter", booksFilter);
        }
        return this.client.document(LIBRARY_WITH_DATES)
                .variables(variables)
                .retrieveSync("libraryWithDates")
                .toEntity(Library2.class);
    }

    public Library3 libraryWithTitles(String name, Integer booksFirst) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("name", name);
        variables.put("booksFirst", booksFirst);
        return this.client.document(LIBRARY_WITH_TITLES)
                .variables(variables)
                .retrieveSync("libraryWithTitles")
                .toEntity(Library3.class);
    }

    public List<SearchResult> search(BookFilter filter, String text) {
        Map<String, Object> variables = new LinkedHashMap<>();
        if (filter != null) {
            variables.put("filter", filter);
        }
        if (text != null) {
            variables.put("text", text);
        }
        return this.client.document(SEARCH)
                .variables(variables)
                .retrieveSync("search")
                .toEntityList(SearchResult.class);
    }

    /**
     * The shelves of each room
     */
    public List<List<Shelf>> shelves(List<List<Integer>> positions, ShelfFilter filter) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("positions", positions);
        if (filter != null) {
            variables.put("filter", filter);
        }
        return this.client.document(SHELVES)
                .variables(variables)
                .retrieveSync("shelves")
                .toEntity(new ParameterizedTypeReference<List<List<Shelf>>>() {
                });
    }

    /**
     * The shelves of each room
     */
    public List<List<Shelf2>> shelvesWithTitles(List<List<Integer>> positions) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("positions", positions);
        return this.client.document(SHELVES_WITH_TITLES)
                .variables(variables)
                .retrieveSync("shelvesWithTitles")
                .toEntity(new ParameterizedTypeReference<List<List<Shelf2>>>() {
                });
    }

    public AddBookPayload addBook(AddBookInput input) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("input", input);
        return this.client.document(ADD_BOOK)
                .variables(variables)
                .retrieveSync("addBook")
                .toEntity(AddBookPayload.class);
    }

    public UpdateBookPayload updateBook(UpdateBookInput input) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("input", input);
        return this.client.document(UPDATE_BOOK)
                .variables(variables)
                .retrieveSync("updateBook")
                .toEntity(UpdateBookPayload.class);
    }

    public UpdateBookPayload renameBook(RenameBookInput input) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("input", input);
        return this.client.document(RENAME_BOOK)
                .variables(variables)
                .retrieveSync("renameBook")
                .toEntity(UpdateBookPayload.class);
    }

    public UpdateBookPayload moveBook(UpdateBookInput2 change) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("change", change);
        return this.client.document(MOVE_BOOK)
                .variables(variables)
                .retrieveSync("moveBook")
                .toEntity(UpdateBookPayload.class);
    }

    public UpdateBookPayload changeDetails(ChangeDetailsInput input) {
        Map<String, Object> variables = new LinkedHashMap<>();
        variables.put("input", input);
        return this.client.document(CHANGE_DETAILS)
                .variables(variables)
                .retrieveSync("changeDetails")
                .toEntity(UpdateBookPayload.class);
    }
}
