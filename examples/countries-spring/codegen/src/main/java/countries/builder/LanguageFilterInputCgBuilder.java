package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class LanguageFilterInputCgBuilder extends CgInputBuilder<LanguageFilterInputCgBuilder> {

    public LanguageFilterInputCgBuilder() {
        super("LanguageFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public LanguageFilterInputCgBuilder $_addAllFields() {
        $_field("code");
        return this;
    }

    public LanguageFilterInputCgBuilder code() {
        return $_field("code");
    }

    public LanguageFilterInputCgBuilder code(Consumer<StringQueryOperatorInputCgBuilder> selection) {
        return $_field("code", new StringQueryOperatorInputCgBuilder(), selection);
    }

    public LanguageFilterInputCgBuilder code(Consumer<StringQueryOperatorInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("code", new StringQueryOperatorInputCgBuilder(), selection, options);
    }
}
