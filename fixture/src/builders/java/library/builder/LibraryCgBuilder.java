package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class LibraryCgBuilder extends CgTypeBuilder<LibraryCgBuilder> {

    public LibraryCgBuilder() {
        super("Library");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LibraryCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    public LibraryCgBuilder name() {
        return $_field("name");
    }

    public LibraryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public LibraryCgBuilder books(Consumer<BookConnectionCgBuilder> selection) {
        return $_field("books", new BookConnectionCgBuilder(), selection);
    }

    public LibraryCgBuilder books(BookConnectionCgBuilder selection) {
        return $_field("books", selection);
    }

    public LibraryCgBuilder books(Consumer<BookConnectionCgBuilder> selection, Consumer<BooksArgs> options) {
        return $_field("books", new BookConnectionCgBuilder(), selection, new BooksArgs(), options);
    }

    public LibraryCgBuilder books(BookConnectionCgBuilder selection, Consumer<BooksArgs> options) {
        return $_field("books", selection, new BooksArgs(), options);
    }

    /**
     * Arguments of <code>books</code>. The required ones are always parameters of the method.
     */
    public static class BooksArgs extends CgFieldBuilder<BooksArgs> {

        public BooksArgs $_addAllArgs() {
            $_arg("first");
            $_arg("after");
            $_arg("filter");
            return this;
        }

        public BooksArgs first() {
            return $_arg("first");
        }

        public BooksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        public BooksArgs after() {
            return $_arg("after");
        }

        public BooksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        public BooksArgs filter() {
            return $_arg("filter");
        }

        public BooksArgs filter(Consumer<BookFilterCgBuilder> selection) {
            return $_arg("filter", new BookFilterCgBuilder(), selection);
        }

        public BooksArgs filter(Consumer<BookFilterCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filter", new BookFilterCgBuilder(), selection, options);
        }
    }
}
