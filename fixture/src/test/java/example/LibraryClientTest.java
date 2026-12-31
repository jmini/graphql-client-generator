package example;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import fr.jmini.gqlcg.testserver.GraphQLServer;
import io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClient;
import io.smallrye.graphql.client.dynamic.api.DynamicGraphQLClientBuilder;
import io.smallrye.graphql.client.typesafe.api.TypesafeGraphQLClientBuilder;
import library.api.LibraryClientApi;
import library.dynamic.LibraryDynamicClient;
import library.model.AddBookInput;
import library.model.Author;
import library.model.Book4;
import library.model.BookChange;
import library.model.BookClass;
import library.model.BookDetailsInput;
import library.model.BookDetailsInput2;
import library.model.BookFilter;
import library.model.BookFilter2;
import library.model.BookNode;
import library.model.BookTitle;
import library.model.ChangeDetailsInput;
import library.model.DateTime;
import library.model.HasBooks;
import library.model.HasRows;
import library.model.LanguageChange;
import library.model.Library;
import library.model.Node;
import library.model.NodeId;
import library.model.PagesChange;
import library.model.RenameBookInput;
import library.model.Shelf;
import library.model.ShelfFilter;
import library.model.TitledBook;
import library.model.UpdateBookInput;
import library.model.UpdateBookInput2;
import mapped.api.MappedClientApi;

class LibraryClientTest {

    private static final Map<String, Object> AUTHOR = Map.of("type", "Author", "id", "a1", "createdAt", "2026-01-02T03:04:05Z", "name", "Ada");
    private static final Map<String, Object> BOOK = Map.of("type", "Book", "id", "b1", "createdAt", "2026-01-02T03:04:05Z", "title", "Notes", "class", "ESSAY", "rating", 4.5, "author", AUTHOR, "reviews", List.of("good"),
            "publishedAt", "2026-02-03T00:00:00Z");
    private static final Map<String, Object> SHELF = Map.of("name", "S1", "labels", List.of(List.of("a", "b"), List.of()), "openedAt", Arrays.asList(null, Arrays.asList("2026-01-02T03:04:05Z", null)),
            "rows", List.of(List.of(BOOK), List.of()));

    private static GraphQLServer server;
    private static LibraryClientApi client;

    @BeforeAll
    static void start() throws Exception {
        server = GraphQLServer.ofSchema("library.graphql", Map.of(
                "Query.node", env -> env.getArgument("id")
                        .equals("b1") ? BOOK : AUTHOR,
                "Query.nodes", env -> List.of(BOOK, AUTHOR),
                "Query.library", env -> Map.of("name", env.<String>getArgument("name"), "books", Map.of("nodes", List.of(BOOK), "endCursor", "c")),
                "Query.search", env -> List.of(BOOK, AUTHOR, Map.of("type", "Magazine", "id", "m1")),
                "Query.shelves", env -> List.of(List.of(SHELF), List.of()),
                "Mutation.addBook", env -> Map.of("book", BOOK, "errors", List.of()),
                "Mutation.updateBook", env -> Map.of("errors", List.of("read only"))));
        client = client(LibraryClientApi.class);
    }

    private static <T> T client(Class<T> api) {
        return TypesafeGraphQLClientBuilder.newBuilder()
                .endpoint(server.uri())
                .build(api);
    }

    @AfterAll
    static void stop() {
        server.close();
    }

    @Test
    void interfaceWithFields() {
        Node book = client.node("b1");
        assertThat(book).isEqualTo(new BookNode().setId("b1")
                .setCreatedAt(new DateTime("2026-01-02T03:04:05Z"))
                .setTitle("Notes"));
        assertThat(client.node("a1")).isInstanceOf(Node.Author.class)
                .extracting(Node::getId)
                .isEqualTo("a1");
        assertThat(server.lastQuery()).startsWith("query node($id: ID!)")
                .doesNotContain("typename:");
    }

    @Test
    void onlyFieldsOfTheInterface() {
        assertThat(client.nodes(List.of("b1", "a1"), 5)).containsExactly(new NodeId().setId("b1"), new NodeId().setId("a1"));
        assertThat(server.lastQuery()).isEqualTo("query nodes($ids: [ID!]!, $first: Int) { nodes(ids: $ids, first: $first) {id} }");
    }

    @Test
    void nestedArguments() {
        BookFilter filter = new BookFilter().set_default(true)
                .set_class(BookClass.ESSAY)
                .setSince(new DateTime("2026-01-01T00:00:00Z"))
                .setOr(List.of(new BookFilter().set_default(false)));
        Library library = client.library("City", 3, null, filter, 2, "en", "fr");
        assertThat(library.getBooks()
                .getNodes()).hasSize(1)
                        .allSatisfy(book -> {
                            assertThat(book.get_class()).isEqualTo(BookClass.ESSAY);
                            assertThat(book.getRating()).isEqualTo(4.5);
                            assertThat(book.getAuthor()).isEqualTo(new Author().setName("Ada"));
                            assertThat(book.getFrenchReviews()).containsExactly("good");
                        });
        assertThat(server.lastQuery()).contains("$pageSize: Int", "books(first: $pageSize, after: $booksAfter, filter: $booksFilter)", "_class:class", "frenchReviews:reviews(language: $frenchReviewsLanguage)");
        assertThat(server.lastVariables()).containsEntry("booksFilter", Map.of("default", true, "class", "ESSAY", "since", "2026-01-01T00:00:00Z", "or", List.of(Map.of("default", false))));
    }

    @Test
    void listsOfLists() {
        DateTime date = new DateTime("2026-01-02T03:04:05Z");
        List<List<Shelf>> rooms = client.shelves(List.of(List.of(1, 2), List.of()), new ShelfFilter().setLabels(List.of(List.of("a", "b"), List.of("c")))
                .setOpenedAt(List.of(List.of(date))));
        assertThat(rooms).hasSize(2);
        assertThat(rooms.get(1)).isEmpty();
        assertThat(rooms.get(0)).containsExactly(new Shelf().setName("S1")
                .setLabels(List.of(List.of("a", "b"), List.of()))
                .setOpenedAt(Arrays.asList(null, Arrays.asList(date, null)))
                .setRows(List.of(List.of(new Book4().setId("b1")
                        .setTitle("Notes")), List.of())));
        assertThat(server.lastVariables()).isEqualTo(Map.of("positions", List.of(List.of(1, 2), List.of()),
                "filter", Map.of("labels", List.of(List.of("a", "b"), List.of("c")), "openedAt", List.of(List.of("2026-01-02T03:04:05Z")))));

        HasRows shelf = client.shelvesWithTitles(List.of())
                .get(0)
                .get(0);
        List<? extends List<? extends TitledBook>> rows = shelf.getRows();
        assertThat(rows.get(0)).extracting(TitledBook::getTitle)
                .containsExactly("Notes");
    }

    @Test
    void unknownTypeOfAUnion() {
        assertThat(client.search(null, "a")).hasSize(3)
                .contains(new BookTitle().setTitle("Notes"), new Author().setName("Ada"));
    }

    @Test
    void mutation() {
        AddBookInput input = new AddBookInput().setTitle("Notes")
                .setAuthorId("a1")
                .setTags(List.of("x"));
        assertThat(client.addBook(input)
                .getBook()
                .getId()).isEqualTo("b1");
    }

    @Test
    void sharedInterfaces() {
        HasBooks withDates = client.libraryWithDates("City", null);
        HasBooks withTitles = client.libraryWithTitles("City", 3);
        for (HasBooks library : List.of(withDates, withTitles)) {
            List<? extends TitledBook> books = library.getBooks()
                    .getNodes();
            assertThat(books).extracting(TitledBook::getTitle)
                    .containsExactly("Notes");
        }
        assertThat(server.lastQuery()).contains("$booksFirst: Int!");
        assertThat(client.libraryWithDates("City", new BookFilter2().setSince(new DateTime("2026-01-01T00:00:00Z")))
                .getBooks()
                .getNodes()
                .get(0)
                .getPublishedAt()).isEqualTo(new DateTime("2026-02-03T00:00:00Z"));
    }

    @Test
    void selectedInputFields() {
        assertThat(client.renameBook(new RenameBookInput().setId("b1")
                .setTitle("New"))
                .getErrors()).containsExactly("read only");
        assertThat(server.lastQuery()).contains("$input: UpdateBookInput!");
        assertThat(server.lastVariables()).isEqualTo(Map.of("input", Map.of("id", "b1", "title", "New")));

        UpdateBookInput2 change = new UpdateBookInput2();
        ((BookChange) change).setId("b1");
        client.moveBook(change.setDetails(new BookDetailsInput2().setPages(3)));
        Map<String, Object> expected = new HashMap<>(Map.of("id", "b1", "details", Map.of("pages", 3)));
        // A nullable field without value is sent
        expected.put("createdAt", null);
        assertThat(server.lastVariables()).isEqualTo(Map.of("change", expected));
    }

    @Test
    void oneOfTwoInputs() {
        client.changeDetails(new ChangeDetailsInput().setId("b1")
                .setDetails(new LanguageChange().setLanguage("fr")));
        // No null for the pages
        assertThat(server.lastVariables()).isEqualTo(Map.of("input", Map.of("id", "b1", "details", Map.of("language", "fr"))));

        client.changeDetails(new ChangeDetailsInput().setId("b1")
                .setDetails(new PagesChange()));
        Map<String, Object> withoutPages = new HashMap<>();
        withoutPages.put("pages", null);
        assertThat(server.lastVariables()).isEqualTo(Map.of("input", Map.of("id", "b1", "details", withoutPages)));
    }

    @Test
    void recursiveInput() {
        client.updateBook(new UpdateBookInput().setId("b1")
                .setDetails(new BookDetailsInput().setSequel(new UpdateBookInput().setId("b2"))));
        assertThat(server.lastVariables()).isEqualTo(Map.of("input", Map.of("id", "b1", "details", Map.of("sequel", Map.of("id", "b2")))));
    }

    @Test
    void mappedScalar() {
        MappedClientApi mapped = client(MappedClientApi.class);
        OffsetDateTime date = OffsetDateTime.parse("2026-01-02T03:04:05Z");
        assertThat(mapped.nodes(List.of("b1"))
                .get(0)
                .getCreatedAt()).isEqualTo(date);
        mapped.search(new mapped.model.BookFilter().setSince(date));
        assertThat(server.lastVariables()).isEqualTo(Map.of("filter", Map.of("since", "2026-01-02T03:04:05Z")));
    }

    @Test
    void dynamicClient() throws Exception {
        try (DynamicGraphQLClient dynamicClient = DynamicGraphQLClientBuilder.newBuilder()
                .url(server.uri()
                        .toString())
                .build()) {
            LibraryDynamicClient library = new LibraryDynamicClient(dynamicClient);
            assertThat(library.search(Map.of("since", "2026-01-01T00:00:00Z"), null)
                    .getData()
                    .getJsonArray("search")).hasSize(3);
            assertThat(server.lastVariables()).containsOnlyKeys("filter");
            assertThat(library.library("City", 3, null, null, 2, "en", "fr")
                    .getErrors()).isNullOrEmpty();
            assertThat(library.nodes(List.of("b1"), null)
                    .getData()
                    .getJsonArray("nodes")).hasSize(2);
        }
    }
}
