package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class LanguageCgBuilder extends CgTypeBuilder<LanguageCgBuilder> {

    public LanguageCgBuilder() {
        super("Language");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LanguageCgBuilder $_addAllFields() {
        $_field("code");
        $_field("name");
        $_field("native");
        $_field("rtl");
        return this;
    }

    public LanguageCgBuilder code() {
        return $_field("code");
    }

    public LanguageCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    public LanguageCgBuilder countries(Consumer<CountryCgBuilder> selection) {
        return $_field("countries", new CountryCgBuilder(), selection);
    }

    public LanguageCgBuilder countries(CountryCgBuilder selection) {
        return $_field("countries", selection);
    }

    public LanguageCgBuilder countries(Consumer<CountryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("countries", new CountryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public LanguageCgBuilder countries(CountryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("countries", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public LanguageCgBuilder name() {
        return $_field("name");
    }

    public LanguageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    public LanguageCgBuilder native_() {
        return $_field("native");
    }

    public LanguageCgBuilder native_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("native", new CgFieldBuilder.WithoutArgs(), options);
    }

    public LanguageCgBuilder rtl() {
        return $_field("rtl");
    }

    public LanguageCgBuilder rtl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rtl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
