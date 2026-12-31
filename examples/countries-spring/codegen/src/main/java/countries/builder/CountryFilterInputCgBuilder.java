package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class CountryFilterInputCgBuilder extends CgInputBuilder<CountryFilterInputCgBuilder> {

    public CountryFilterInputCgBuilder() {
        super("CountryFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CountryFilterInputCgBuilder $_addAllFields() {
        $_field("code");
        $_field("continent");
        $_field("currency");
        $_field("name");
        return this;
    }

    public CountryFilterInputCgBuilder code() {
        return $_field("code");
    }

    public CountryFilterInputCgBuilder code(Consumer<StringQueryOperatorInputCgBuilder> selection) {
        return $_field("code", new StringQueryOperatorInputCgBuilder(), selection);
    }

    public CountryFilterInputCgBuilder code(Consumer<StringQueryOperatorInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("code", new StringQueryOperatorInputCgBuilder(), selection, options);
    }

    public CountryFilterInputCgBuilder continent() {
        return $_field("continent");
    }

    public CountryFilterInputCgBuilder continent(Consumer<StringQueryOperatorInputCgBuilder> selection) {
        return $_field("continent", new StringQueryOperatorInputCgBuilder(), selection);
    }

    public CountryFilterInputCgBuilder continent(Consumer<StringQueryOperatorInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("continent", new StringQueryOperatorInputCgBuilder(), selection, options);
    }

    public CountryFilterInputCgBuilder currency() {
        return $_field("currency");
    }

    public CountryFilterInputCgBuilder currency(Consumer<StringQueryOperatorInputCgBuilder> selection) {
        return $_field("currency", new StringQueryOperatorInputCgBuilder(), selection);
    }

    public CountryFilterInputCgBuilder currency(Consumer<StringQueryOperatorInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("currency", new StringQueryOperatorInputCgBuilder(), selection, options);
    }

    public CountryFilterInputCgBuilder name() {
        return $_field("name");
    }

    public CountryFilterInputCgBuilder name(Consumer<StringQueryOperatorInputCgBuilder> selection) {
        return $_field("name", new StringQueryOperatorInputCgBuilder(), selection);
    }

    public CountryFilterInputCgBuilder name(Consumer<StringQueryOperatorInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("name", new StringQueryOperatorInputCgBuilder(), selection, options);
    }
}
