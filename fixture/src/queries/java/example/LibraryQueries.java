package example;

import fr.jmini.gqlcg.query.SelectedOperations;
import library.builder.LibraryCg;

public class LibraryQueries {

    public static SelectedOperations select() {
        return new LibraryCg()
                .query(q -> q
                        // Fields of the interface, more fields for one type
                        .node(n -> n
                                .id()
                                .createdAt()
                                .$_onBook(b -> b.title()
                                        .$_hints(h -> h.className("BookNode"))))
                        // Only fields of the interface: a simple class
                        .nodes(n -> n
                                .id()
                                .$_hints(h -> h.className("NodeId")), f -> f.first())
                        // The nested arguments are parameters of the method
                        .library(l -> l
                                .name()
                                .books(b -> b
                                        .endCursor()
                                        .nodes(n -> n
                                                .title()
                                                .class_()
                                                .rating()
                                                .author(a -> a.name())
                                                .reviews(r -> r.minimum())
                                                .reviews(r -> r.$_hints(h -> h.alias("frenchReviews")))),
                                        f -> f.$_addAllArgs()
                                                .first(a -> a.$_hints(h -> h.parameterName("pageSize")))))
                        // Two selections of the same types, with interfaces at each level
                        .library(l -> l
                                .name()
                                .books(b -> b
                                        .nodes(n -> n
                                                .title()
                                                .publishedAt(f -> f.$_hints(h -> h.scalar("DateTime")))
                                                .$_hints(h -> h.interfaceName("TitledBook")))
                                        .$_hints(h -> h.interfaceName("Books")),
                                        f -> f.filter(i -> i.since()))
                                .$_hints(h -> h.alias("libraryWithDates")
                                        .interfaceName("HasBooks")))
                        .library(l -> l
                                .books(b -> b
                                        .nodes(n -> n
                                                .title()
                                                .$_hints(h -> h.interfaceName("TitledBook")))
                                        .$_hints(h -> h.interfaceName("Books")),
                                        f -> f.first(a -> a.$_hints(h -> h.nonNull())))
                                .$_hints(h -> h.alias("libraryWithTitles")
                                        .interfaceName("HasBooks")))
                        // The same field with two types
                        .search(s -> s
                                .$_onBook(b -> b.title()
                                        .$_hints(h -> h.className("BookTitle")))
                                .$_onAuthor(a -> a.name()), f -> f.$_addAllArgs())
                        // Lists of lists, also in a shared interface
                        .shelves(s -> s
                                .name()
                                .labels()
                                .openedAt()
                                .rows(b -> b.id()
                                        .title()
                                        .$_hints(h -> h.interfaceName("TitledBook")))
                                .$_hints(h -> h.interfaceName("HasRows")), f -> f.$_addAllArgs())
                        .shelves(s -> s
                                .rows(b -> b.title()
                                        .$_hints(h -> h.interfaceName("TitledBook")))
                                .$_hints(h -> h.alias("shelvesWithTitles")
                                        .interfaceName("HasRows"))))
                .mutation(m -> m
                        .addBook(b -> b.errors()
                                .book(k -> k.id()
                                        .$_hints(h -> h.className("BookId")))
                                .$_hints(h -> h.interfaceName("Payload")
                                        .interfaceName("java.io.Serializable")))
                        // All the fields of the input
                        .updateBook(b -> b.errors()
                                .$_hints(h -> h.interfaceName("Payload")))
                        // Only the title, and the required id
                        .updateBook(b -> b.errors()
                                .$_hints(h -> h.alias("renameBook")
                                        .interfaceName("Payload")),
                                f -> f.input(i -> i.title()
                                        .$_hints(h -> h.className("RenameBookInput")
                                                .interfaceName("BookChange"))))
                        .updateBook(b -> b.errors()
                                .$_hints(h -> h.alias("moveBook")
                                        .interfaceName("Payload")),
                                f -> f.input(i -> i
                                        .createdAt(o -> o.$_hints(h -> h.nullable()))
                                        .details(d -> d.pages())
                                        .$_hints(h -> h.interfaceName("BookChange")), a -> a.$_hints(h -> h.parameterName("change"))))
                        // The details are one of two classes
                        .updateBook(b -> b.errors()
                                .$_hints(h -> h.alias("changeDetails")
                                        .interfaceName("Payload")),
                                f -> f.input(i -> i
                                        // tag::one-of[]
                                        .details(d -> d.pages(o -> o.$_hints(h -> h.nullable()))
                                                .$_hints(h -> h.className("PagesChange")
                                                        .interfaceName("DetailsChange")))
                                        .details(d -> d.language()
                                                .$_hints(h -> h.className("LanguageChange")
                                                        .interfaceName("DetailsChange")))
                                        // end::one-of[]
                                        .$_hints(h -> h.className("ChangeDetailsInput")))))
                .build();
    }
}
