package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class BookDetailsInputCgBuilder extends CgInputBuilder<BookDetailsInputCgBuilder> {

    public BookDetailsInputCgBuilder() {
        super("BookDetailsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public BookDetailsInputCgBuilder $_addAllFields() {
        $_field("language");
        $_field("pages");
        $_field("sequel");
        return this;
    }

    public BookDetailsInputCgBuilder language() {
        return $_field("language");
    }

    public BookDetailsInputCgBuilder language(Consumer<CgInputFieldBuilder> options) {
        return $_field("language", options);
    }

    public BookDetailsInputCgBuilder pages() {
        return $_field("pages");
    }

    public BookDetailsInputCgBuilder pages(Consumer<CgInputFieldBuilder> options) {
        return $_field("pages", options);
    }

    public BookDetailsInputCgBuilder sequel() {
        return $_field("sequel");
    }

    public BookDetailsInputCgBuilder sequel(Consumer<UpdateBookInputCgBuilder> selection) {
        return $_field("sequel", new UpdateBookInputCgBuilder(), selection);
    }

    public BookDetailsInputCgBuilder sequel(Consumer<UpdateBookInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("sequel", new UpdateBookInputCgBuilder(), selection, options);
    }
}
