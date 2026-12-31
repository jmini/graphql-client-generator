package example;

import fr.jmini.gqlcg.query.SelectedOperations;
import library.builder.LibraryCg;

/** For a client with a Java type for a scalar. */
public class MappedQueries {

    public static SelectedOperations select() {
        return new LibraryCg()
                .query(q -> q
                        .nodes(n -> n.createdAt())
                        .search(s -> s.$_onBook(b -> b.createdAt()), f -> f.filter()))
                .build();
    }
}
