package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AddBookInputCgBuilder extends CgInputBuilder<AddBookInputCgBuilder> {

    public AddBookInputCgBuilder() {
        super("AddBookInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AddBookInputCgBuilder $_addAllFields() {
        $_field("title");
        $_field("authorId");
        $_field("tags");
        return this;
    }

    public AddBookInputCgBuilder title() {
        return $_field("title");
    }

    public AddBookInputCgBuilder title(Consumer<CgInputFieldBuilder> options) {
        return $_field("title", options);
    }

    public AddBookInputCgBuilder authorId() {
        return $_field("authorId");
    }

    public AddBookInputCgBuilder authorId(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorId", options);
    }

    public AddBookInputCgBuilder tags() {
        return $_field("tags");
    }

    public AddBookInputCgBuilder tags(Consumer<CgInputFieldBuilder> options) {
        return $_field("tags", options);
    }
}
