package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BookConnectionCgBuilder extends CgTypeBuilder<BookConnectionCgBuilder> {

    public BookConnectionCgBuilder() {
        super("BookConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BookConnectionCgBuilder $_addAllFields() {
        $_field("endCursor");
        return this;
    }

    public BookConnectionCgBuilder nodes(Consumer<BookCgBuilder> selection) {
        return $_field("nodes", new BookCgBuilder(), selection);
    }

    public BookConnectionCgBuilder nodes(BookCgBuilder selection) {
        return $_field("nodes", selection);
    }

    public BookConnectionCgBuilder nodes(Consumer<BookCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new BookCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookConnectionCgBuilder nodes(BookCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The next page
     */
    public BookConnectionCgBuilder endCursor() {
        return $_field("endCursor");
    }

    /**
     * The next page
     */
    public BookConnectionCgBuilder endCursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endCursor", new CgFieldBuilder.WithoutArgs(), options);
    }
}
