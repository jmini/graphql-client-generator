package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ShelfFilterCgBuilder extends CgInputBuilder<ShelfFilterCgBuilder> {

    public ShelfFilterCgBuilder() {
        super("ShelfFilter");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ShelfFilterCgBuilder $_addAllFields() {
        $_field("labels");
        $_field("openedAt");
        return this;
    }

    public ShelfFilterCgBuilder labels() {
        return $_field("labels");
    }

    public ShelfFilterCgBuilder labels(Consumer<CgInputFieldBuilder> options) {
        return $_field("labels", options);
    }

    public ShelfFilterCgBuilder openedAt() {
        return $_field("openedAt");
    }

    public ShelfFilterCgBuilder openedAt(Consumer<CgInputFieldBuilder> options) {
        return $_field("openedAt", options);
    }
}
