package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AuthorCgBuilder extends CgTypeBuilder<AuthorCgBuilder> {

    public AuthorCgBuilder() {
        super("Author");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuthorCgBuilder $_addAllFields() {
        $_field("id");
        $_field("createdAt");
        $_field("name");
        return this;
    }

    public AuthorCgBuilder id() {
        return $_field("id");
    }

    public AuthorCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AuthorCgBuilder createdAt() {
        return $_field("createdAt");
    }

    public AuthorCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AuthorCgBuilder name() {
        return $_field("name");
    }

    public AuthorCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AuthorCgBuilder books(Consumer<BookConnectionCgBuilder> selection) {
        return $_field("books", new BookConnectionCgBuilder(), selection);
    }

    public AuthorCgBuilder books(BookConnectionCgBuilder selection) {
        return $_field("books", selection);
    }

    public AuthorCgBuilder books(Consumer<BookConnectionCgBuilder> selection, Consumer<BooksArgs> options) {
        return $_field("books", new BookConnectionCgBuilder(), selection, new BooksArgs(), options);
    }

    public AuthorCgBuilder books(BookConnectionCgBuilder selection, Consumer<BooksArgs> options) {
        return $_field("books", selection, new BooksArgs(), options);
    }

    /**
     * Arguments of <code>books</code>. The required ones are always parameters of the method.
     */
    public static class BooksArgs extends CgFieldBuilder<BooksArgs> {

        public BooksArgs $_addAllArgs() {
            $_arg("first");
            return this;
        }

        public BooksArgs first() {
            return $_arg("first");
        }

        public BooksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }
}
