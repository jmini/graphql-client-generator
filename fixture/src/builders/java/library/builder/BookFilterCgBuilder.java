package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class BookFilterCgBuilder extends CgInputBuilder<BookFilterCgBuilder> {

    public BookFilterCgBuilder() {
        super("BookFilter");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public BookFilterCgBuilder $_addAllFields() {
        $_field("default");
        $_field("class");
        $_field("since");
        $_field("or");
        return this;
    }

    public BookFilterCgBuilder default_() {
        return $_field("default");
    }

    public BookFilterCgBuilder default_(Consumer<CgInputFieldBuilder> options) {
        return $_field("default", options);
    }

    public BookFilterCgBuilder class_() {
        return $_field("class");
    }

    public BookFilterCgBuilder class_(Consumer<CgInputFieldBuilder> options) {
        return $_field("class", options);
    }

    public BookFilterCgBuilder since() {
        return $_field("since");
    }

    public BookFilterCgBuilder since(Consumer<CgInputFieldBuilder> options) {
        return $_field("since", options);
    }

    public BookFilterCgBuilder or() {
        return $_field("or");
    }

    public BookFilterCgBuilder or(Consumer<BookFilterCgBuilder> selection) {
        return $_field("or", new BookFilterCgBuilder(), selection);
    }

    public BookFilterCgBuilder or(Consumer<BookFilterCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("or", new BookFilterCgBuilder(), selection, options);
    }
}
