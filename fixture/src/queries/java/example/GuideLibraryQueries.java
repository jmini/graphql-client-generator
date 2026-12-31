package example;

import fr.jmini.gqlcg.query.SelectedOperations;
import library.builder.BookCgBuilder;
import library.builder.LibraryCg;

/** The examples of the documentation about a library. They are only compiled, and used by a test: no client is generated from them. */
public class GuideLibraryQueries {

    public static SelectedOperations select() {
        return new LibraryCg()
                .query(q -> q
                        .library(l -> l
                                // tag::argument[]
                                .books(b -> b.nodes(n -> n.title()), f -> f.first())
                                // end::argument[]
                                .$_hints(h -> h.alias("titles")))
                        // tag::description[]
                        .library(l -> l.name()
                                .$_hints(h -> h
                                        .alias("getLibraryName") // <1>
                                        .description("Finds only the name of the library.")
                                        .className("NamedLibrary") // <2>
                                        .classDescription("A library without its books.")))
                        // end::description[]
                        // tag::hint[]
                        .library(l -> l.name()
                                .$_hints(h -> h
                                        .alias("findName")
                                        .description("Finds only the name of the library.")
                                        .className("LibraryName")
                                        .interfaceName("HasName")))
                        // end::hint[]
                        .search(s -> s.$_onBook(book(true))))
                .mutation(m -> m
                        // tag::input[]
                        .updateBook(b -> b.errors(), f -> f.input(i -> i.title()))
                // end::input[]
                )
                .build();
    }

    // tag::method[]
    private static BookCgBuilder book(boolean withAuthor) {
        BookCgBuilder book = new BookCgBuilder().id()
                .title();
        return withAuthor ? book.author(a -> a.name()) : book;
    }
    // end::method[]
}
