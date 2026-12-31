package example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.graphql.client.FieldAccessException;
import org.springframework.graphql.client.HttpSyncGraphQlClient;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;

import fr.jmini.gqlcg.testserver.GraphQLServer;
import guide.api.SuperheroesClient;
import guide.model.Attribute;
import guide.model.Superhero;
import guide.model.Superpower;
import library.api.LibraryClient;
import library.model.Author;
import library.model.Book4;
import library.model.BookClass;
import library.model.BookDetailsInput2;
import library.model.BookFilter;
import library.model.BookNode;
import library.model.BookTitle;
import library.model.ChangeDetailsInput;
import library.model.DateTime;
import library.model.HasRows;
import library.model.LanguageChange;
import library.model.Library;
import library.model.Node;
import library.model.NodeId;
import library.model.PagesChange;
import library.model.SearchResult;
import library.model.Shelf;
import library.model.ShelfFilter;
import library.model.TitledBook;
import library.model.UpdateBookInput2;
import mapped.api.MappedClient;

/** The same tests run with Spring Boot 3 (Jackson 2) and Spring Boot 4 (Jackson 3). */
class SpringClientTest {

    private static final Map<String, Object> AUTHOR = Map.of("type", "Author", "id", "a1", "createdAt", "2026-01-02T03:04:05Z", "name", "Ada");
    private static final Map<String, Object> BOOK = Map.of("type", "Book", "id", "b1", "createdAt", "2026-01-02T03:04:05Z", "title", "Notes", "class", "ESSAY", "rating", 4.5, "author", AUTHOR, "reviews", List.of("good"),
            "publishedAt", "2026-02-03T00:00:00Z");
    private static final Map<String, Object> SHELF = Map.of("name", "S1", "labels", List.of(List.of("a", "b"), List.of()), "openedAt", Arrays.asList(null, Arrays.asList("2026-01-02T03:04:05Z", null)),
            "rows", List.of(List.of(BOOK), List.of()));

    private static GraphQLServer server;
    private static HttpSyncGraphQlClient graphQlClient;
    private static LibraryClient client;

    @BeforeAll
    static void start() throws Exception {
        server = GraphQLServer.ofSchema("library.graphql", Map.of(
                "Query.node", env -> switch (env.<String>getArgument("id")) {
                case "b1" -> BOOK;
                case "a1" -> AUTHOR;
                case "none" -> null;
                default -> throw new IllegalStateException("unknown id");
                },
                "Query.nodes", env -> List.of(BOOK, AUTHOR),
                "Query.library", env -> Map.of("name", env.<String>getArgument("name"), "books", Map.of("nodes", List.of(BOOK), "endCursor", "c")),
                "Query.search", env -> List.of(BOOK, AUTHOR, Map.of("type", "Magazine", "id", "m1")),
                "Query.shelves", env -> List.of(List.of(SHELF), List.of()),
                "Mutation.addBook", env -> Map.of("book", BOOK, "errors", List.of()),
                "Mutation.updateBook", env -> Map.of("errors", List.of("read only"))));
        graphQlClient = client(server);
        client = new LibraryClient(graphQlClient);
    }

    private static HttpSyncGraphQlClient client(GraphQLServer server) {
        return HttpSyncGraphQlClient.create(RestClient.create(server.uri()
                .toString()));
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
    }

    @Test
    void nullAndError() {
        assertThat(client.node("none")).isNull();
        assertThatThrownBy(() -> client.node("other")).isInstanceOf(FieldAccessException.class)
                .hasMessageContaining("unknown id");
    }

    @Test
    void optionalArgument() {
        assertThat(client.nodes(List.of("b1", "a1"), null)).containsExactly(new NodeId().setId("b1"), new NodeId().setId("a1"));
        // Not null, the server uses its default value
        assertThat(server.lastVariables()).isEqualTo(Map.of("ids", List.of("b1", "a1")));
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
                            // Also a type of the union SearchResult, but here without its name
                            assertThat(book.getAuthor()).isEqualTo(new Author().setName("Ada"));
                            assertThat(book.getFrenchReviews()).containsExactly("good");
                        });
        assertThat(server.lastVariables()).isEqualTo(Map.of("name", "City", "pageSize", 3, "reviewsMinimum", 2, "reviewsLanguage", "en", "frenchReviewsLanguage", "fr",
                "booksFilter", Map.of("default", true, "class", "ESSAY", "since", "2026-01-01T00:00:00Z", "or", List.of(Map.of("default", false)))));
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
    void union() {
        List<SearchResult> found = client.search(null, "a");
        assertThat(found).hasSize(3)
                .contains(new BookTitle().setTitle("Notes"), new Author().setName("Ada"));
        assertThat(found.get(2)).isInstanceOf(SearchResult.Magazine.class);
    }

    @Test
    void sharedInterfaces() {
        List<? extends TitledBook> books = client.libraryWithDates("City", null)
                .getBooks()
                .getNodes();
        assertThat(books).extracting(TitledBook::getTitle)
                .containsExactly("Notes");
    }

    @Test
    void nullOrNotSent() {
        assertThat(client.moveBook(new UpdateBookInput2().setId("b1")
                .setDetails(new BookDetailsInput2()))
                .getErrors()).containsExactly("read only");
        Map<String, Object> expected = new HashMap<>(Map.of("id", "b1", "details", Map.of()));
        expected.put("createdAt", null);
        assertThat(server.lastVariables()).isEqualTo(Map.of("change", expected));
    }

    @Test
    void oneOfTwoInputs() {
        client.changeDetails(new ChangeDetailsInput().setId("b1")
                .setDetails(new LanguageChange().setLanguage("fr")));
        assertThat(server.lastVariables()).isEqualTo(Map.of("input", Map.of("id", "b1", "details", Map.of("language", "fr"))));

        client.changeDetails(new ChangeDetailsInput().setId("b1")
                .setDetails(new PagesChange()));
        Map<String, Object> withoutPages = new HashMap<>();
        withoutPages.put("pages", null);
        assertThat(server.lastVariables()).isEqualTo(Map.of("input", Map.of("id", "b1", "details", withoutPages)));
    }

    @Test
    void mappedScalar() {
        assertThat(new MappedClient(graphQlClient).nodes(List.of("b1"))
                .get(0)
                .getCreatedAt()).isEqualTo(OffsetDateTime.parse("2026-01-02T03:04:05Z"));
    }

    /** The settings of the application do not change what is sent. */
    @Test
    void settingsOfJackson() throws Exception {
        ObjectMapper mapper = new ObjectMapper().setPropertyNamingStrategy(PropertyNamingStrategies.UPPER_CAMEL_CASE)
                .setSerializationInclusion(JsonInclude.Include.ALWAYS);
        assertThat(mapper.writeValueAsString(new LanguageChange().setLanguage("fr"))).isEqualTo("{\"language\":\"fr\"}");
        assertThat(mapper.writeValueAsString(new LanguageChange())).isEqualTo("{}");
    }

    @Test
    void guide() throws Exception {
        Map<String, Object> hero = Map.of("name", "Batman", "gender", "MALE", "abilities", List.of(
                Map.of("type", "Attribute", "name", "Strength", "rating", 40),
                Map.of("type", "Superpower", "name", "Money")));
        try (GraphQLServer heroes = GraphQLServer.ofIntrospection(Path.of("src/generateBuilders/resources/superheroes-graphqlschema.json"), Map.of("Query.superhero", env -> hero))) {
            String url = heroes.uri()
                    .toString();
            // tag::client[]
            SuperheroesClient superheroes = new SuperheroesClient(HttpSyncGraphQlClient.create(RestClient.create(url)));

            Superhero batman = superheroes.superhero(1);
            // end::client[]
            assertThat(batman.getAbilities()).containsExactly(new Attribute().setName("Strength")
                    .setRating(40), new Superpower().setName("Money"));
        }
    }
}
