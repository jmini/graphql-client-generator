package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SubdivisionCgBuilder extends CgTypeBuilder<SubdivisionCgBuilder> {

    public SubdivisionCgBuilder() {
        super("Subdivision");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SubdivisionCgBuilder $_addAllFields() {
        $_field("code");
        $_field("emoji");
        $_field("name");
        return this;
    }

    public SubdivisionCgBuilder code() {
        return $_field("code");
    }

    public SubdivisionCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    public SubdivisionCgBuilder emoji() {
        return $_field("emoji");
    }

    public SubdivisionCgBuilder emoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    public SubdivisionCgBuilder name() {
        return $_field("name");
    }

    public SubdivisionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
