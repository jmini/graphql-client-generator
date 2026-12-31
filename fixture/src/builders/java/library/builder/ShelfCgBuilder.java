package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Lists of lists
 */
public class ShelfCgBuilder extends CgTypeBuilder<ShelfCgBuilder> {

    public ShelfCgBuilder() {
        super("Shelf");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ShelfCgBuilder $_addAllFields() {
        $_field("name");
        $_field("labels");
        $_field("openedAt");
        return this;
    }

    public ShelfCgBuilder name() {
        return $_field("name");
    }

    public ShelfCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ShelfCgBuilder labels() {
        return $_field("labels");
    }

    public ShelfCgBuilder labels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labels", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ShelfCgBuilder openedAt() {
        return $_field("openedAt");
    }

    public ShelfCgBuilder openedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ShelfCgBuilder rows(Consumer<BookCgBuilder> selection) {
        return $_field("rows", new BookCgBuilder(), selection);
    }

    public ShelfCgBuilder rows(BookCgBuilder selection) {
        return $_field("rows", selection);
    }

    public ShelfCgBuilder rows(Consumer<BookCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rows", new BookCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public ShelfCgBuilder rows(BookCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rows", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
