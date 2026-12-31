package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AddBookPayloadCgBuilder extends CgTypeBuilder<AddBookPayloadCgBuilder> {

    public AddBookPayloadCgBuilder() {
        super("AddBookPayload");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AddBookPayloadCgBuilder $_addAllFields() {
        $_field("errors");
        return this;
    }

    public AddBookPayloadCgBuilder book(Consumer<BookCgBuilder> selection) {
        return $_field("book", new BookCgBuilder(), selection);
    }

    public AddBookPayloadCgBuilder book(BookCgBuilder selection) {
        return $_field("book", selection);
    }

    public AddBookPayloadCgBuilder book(Consumer<BookCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("book", new BookCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public AddBookPayloadCgBuilder book(BookCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("book", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public AddBookPayloadCgBuilder errors() {
        return $_field("errors");
    }

    public AddBookPayloadCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }
}
