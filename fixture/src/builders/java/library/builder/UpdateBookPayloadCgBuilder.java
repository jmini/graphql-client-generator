package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UpdateBookPayloadCgBuilder extends CgTypeBuilder<UpdateBookPayloadCgBuilder> {

    public UpdateBookPayloadCgBuilder() {
        super("UpdateBookPayload");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UpdateBookPayloadCgBuilder $_addAllFields() {
        $_field("errors");
        return this;
    }

    public UpdateBookPayloadCgBuilder book(Consumer<BookCgBuilder> selection) {
        return $_field("book", new BookCgBuilder(), selection);
    }

    public UpdateBookPayloadCgBuilder book(BookCgBuilder selection) {
        return $_field("book", selection);
    }

    public UpdateBookPayloadCgBuilder book(Consumer<BookCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("book", new BookCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public UpdateBookPayloadCgBuilder book(BookCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("book", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public UpdateBookPayloadCgBuilder errors() {
        return $_field("errors");
    }

    public UpdateBookPayloadCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }
}
