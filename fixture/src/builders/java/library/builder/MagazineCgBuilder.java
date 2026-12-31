package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class MagazineCgBuilder extends CgTypeBuilder<MagazineCgBuilder> {

    public MagazineCgBuilder() {
        super("Magazine");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MagazineCgBuilder $_addAllFields() {
        $_field("id");
        $_field("createdAt");
        $_field("issue");
        $_field("printedAt", "DateTime");
        return this;
    }

    public MagazineCgBuilder id() {
        return $_field("id");
    }

    public MagazineCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    public MagazineCgBuilder createdAt() {
        return $_field("createdAt");
    }

    public MagazineCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public MagazineCgBuilder issue() {
        return $_field("issue");
    }

    public MagazineCgBuilder issue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A DateTime, declared with the wrong type and corrected in the builders
     */
    public MagazineCgBuilder printedAt() {
        return $_field("printedAt", "DateTime");
    }

    /**
     * A DateTime, declared with the wrong type and corrected in the builders
     */
    public MagazineCgBuilder printedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("printedAt", "DateTime", new CgFieldBuilder.WithoutArgs(), options);
    }
}
