package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ContinentFilterInputCgBuilder extends CgInputBuilder<ContinentFilterInputCgBuilder> {

    public ContinentFilterInputCgBuilder() {
        super("ContinentFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ContinentFilterInputCgBuilder $_addAllFields() {
        $_field("code");
        return this;
    }

    public ContinentFilterInputCgBuilder code() {
        return $_field("code");
    }

    public ContinentFilterInputCgBuilder code(Consumer<StringQueryOperatorInputCgBuilder> selection) {
        return $_field("code", new StringQueryOperatorInputCgBuilder(), selection);
    }

    public ContinentFilterInputCgBuilder code(Consumer<StringQueryOperatorInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("code", new StringQueryOperatorInputCgBuilder(), selection, options);
    }
}
