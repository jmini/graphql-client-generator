package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ContinentCgBuilder extends CgTypeBuilder<ContinentCgBuilder> {

    public ContinentCgBuilder() {
        super("Continent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContinentCgBuilder $_addAllFields() {
        $_field("code");
        $_field("name");
        return this;
    }

    public ContinentCgBuilder code() {
        return $_field("code");
    }

    public ContinentCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ContinentCgBuilder countries(Consumer<CountryCgBuilder> selection) {
        return $_field("countries", new CountryCgBuilder(), selection);
    }

    public ContinentCgBuilder countries(CountryCgBuilder selection) {
        return $_field("countries", selection);
    }

    public ContinentCgBuilder countries(Consumer<CountryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("countries", new CountryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public ContinentCgBuilder countries(CountryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("countries", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public ContinentCgBuilder name() {
        return $_field("name");
    }

    public ContinentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
