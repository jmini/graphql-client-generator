package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class UpdateBookInputCgBuilder extends CgInputBuilder<UpdateBookInputCgBuilder> {

    public UpdateBookInputCgBuilder() {
        super("UpdateBookInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public UpdateBookInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("title");
        $_field("createdAt");
        $_field("details");
        return this;
    }

    public UpdateBookInputCgBuilder id() {
        return $_field("id");
    }

    public UpdateBookInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    public UpdateBookInputCgBuilder title() {
        return $_field("title");
    }

    public UpdateBookInputCgBuilder title(Consumer<CgInputFieldBuilder> options) {
        return $_field("title", options);
    }

    public UpdateBookInputCgBuilder createdAt() {
        return $_field("createdAt");
    }

    public UpdateBookInputCgBuilder createdAt(Consumer<CgInputFieldBuilder> options) {
        return $_field("createdAt", options);
    }

    public UpdateBookInputCgBuilder details() {
        return $_field("details");
    }

    public UpdateBookInputCgBuilder details(Consumer<BookDetailsInputCgBuilder> selection) {
        return $_field("details", new BookDetailsInputCgBuilder(), selection);
    }

    public UpdateBookInputCgBuilder details(Consumer<BookDetailsInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("details", new BookDetailsInputCgBuilder(), selection, options);
    }
}
