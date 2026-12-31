package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class StateCgBuilder extends CgTypeBuilder<StateCgBuilder> {

    public StateCgBuilder() {
        super("State");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public StateCgBuilder $_addAllFields() {
        $_field("code");
        $_field("name");
        return this;
    }

    public StateCgBuilder code() {
        return $_field("code");
    }

    public StateCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    public StateCgBuilder country(Consumer<CountryCgBuilder> selection) {
        return $_field("country", new CountryCgBuilder(), selection);
    }

    public StateCgBuilder country(CountryCgBuilder selection) {
        return $_field("country", selection);
    }

    public StateCgBuilder country(Consumer<CountryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("country", new CountryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public StateCgBuilder country(CountryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("country", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public StateCgBuilder name() {
        return $_field("name");
    }

    public StateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
