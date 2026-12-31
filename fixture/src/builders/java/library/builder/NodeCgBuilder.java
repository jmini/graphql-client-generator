package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NodeCgBuilder extends CgTypeBuilder<NodeCgBuilder> {

    public NodeCgBuilder() {
        super("Node");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NodeCgBuilder $_addAllFields() {
        $_field("id");
        $_field("createdAt");
        return this;
    }

    public NodeCgBuilder id() {
        return $_field("id");
    }

    public NodeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date &amp; time, &lt;b&gt;UTC&lt;/b&gt;
     */
    public NodeCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date &amp; time, &lt;b&gt;UTC&lt;/b&gt;
     */
    public NodeCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public NodeCgBuilder $_onAuthor(Consumer<AuthorCgBuilder> selection) {
        return $_on(new AuthorCgBuilder(), selection);
    }

    public NodeCgBuilder $_onAuthor(AuthorCgBuilder selection) {
        return $_on(selection);
    }

    public NodeCgBuilder $_onBook(Consumer<BookCgBuilder> selection) {
        return $_on(new BookCgBuilder(), selection);
    }

    public NodeCgBuilder $_onBook(BookCgBuilder selection) {
        return $_on(selection);
    }

    public NodeCgBuilder $_onMagazine(Consumer<MagazineCgBuilder> selection) {
        return $_on(new MagazineCgBuilder(), selection);
    }

    public NodeCgBuilder $_onMagazine(MagazineCgBuilder selection) {
        return $_on(selection);
    }
}
