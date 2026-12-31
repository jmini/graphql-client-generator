package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CountryCgBuilder extends CgTypeBuilder<CountryCgBuilder> {

    public CountryCgBuilder() {
        super("Country");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CountryCgBuilder $_addAllFields() {
        $_field("awsRegion");
        $_field("capital");
        $_field("code");
        $_field("currencies");
        $_field("currency");
        $_field("emoji");
        $_field("emojiU");
        $_field("name");
        $_field("native");
        $_field("phone");
        $_field("phones");
        return this;
    }

    public CountryCgBuilder awsRegion() {
        return $_field("awsRegion");
    }

    public CountryCgBuilder awsRegion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awsRegion", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder capital() {
        return $_field("capital");
    }

    public CountryCgBuilder capital(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("capital", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder code() {
        return $_field("code");
    }

    public CountryCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder continent(Consumer<ContinentCgBuilder> selection) {
        return $_field("continent", new ContinentCgBuilder(), selection);
    }

    public CountryCgBuilder continent(ContinentCgBuilder selection) {
        return $_field("continent", selection);
    }

    public CountryCgBuilder continent(Consumer<ContinentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("continent", new ContinentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder continent(ContinentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("continent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder currencies() {
        return $_field("currencies");
    }

    public CountryCgBuilder currencies(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currencies", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder currency() {
        return $_field("currency");
    }

    public CountryCgBuilder currency(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currency", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder emoji() {
        return $_field("emoji");
    }

    public CountryCgBuilder emoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder emojiU() {
        return $_field("emojiU");
    }

    public CountryCgBuilder emojiU(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emojiU", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder languages(Consumer<LanguageCgBuilder> selection) {
        return $_field("languages", new LanguageCgBuilder(), selection);
    }

    public CountryCgBuilder languages(LanguageCgBuilder selection) {
        return $_field("languages", selection);
    }

    public CountryCgBuilder languages(Consumer<LanguageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("languages", new LanguageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder languages(LanguageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("languages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder name() {
        return $_field("name");
    }

    public CountryCgBuilder name(Consumer<NameArgs> options) {
        return $_field("name", new NameArgs(), options);
    }

    public CountryCgBuilder native_() {
        return $_field("native");
    }

    public CountryCgBuilder native_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("native", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder phone() {
        return $_field("phone");
    }

    public CountryCgBuilder phone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("phone", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder phones() {
        return $_field("phones");
    }

    public CountryCgBuilder phones(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("phones", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder states(Consumer<StateCgBuilder> selection) {
        return $_field("states", new StateCgBuilder(), selection);
    }

    public CountryCgBuilder states(StateCgBuilder selection) {
        return $_field("states", selection);
    }

    public CountryCgBuilder states(Consumer<StateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("states", new StateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder states(StateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("states", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder subdivisions(Consumer<SubdivisionCgBuilder> selection) {
        return $_field("subdivisions", new SubdivisionCgBuilder(), selection);
    }

    public CountryCgBuilder subdivisions(SubdivisionCgBuilder selection) {
        return $_field("subdivisions", selection);
    }

    public CountryCgBuilder subdivisions(Consumer<SubdivisionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subdivisions", new SubdivisionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CountryCgBuilder subdivisions(SubdivisionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subdivisions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>name</code>. The required ones are always parameters of the method.
     */
    public static class NameArgs extends CgFieldBuilder<NameArgs> {

        public NameArgs $_addAllArgs() {
            $_arg("lang");
            return this;
        }

        public NameArgs lang() {
            return $_arg("lang");
        }

        public NameArgs lang(Consumer<CgArgBuilder> options) {
            return $_arg("lang", options);
        }
    }
}
