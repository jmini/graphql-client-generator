package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class StringQueryOperatorInputCgBuilder extends CgInputBuilder<StringQueryOperatorInputCgBuilder> {

    public StringQueryOperatorInputCgBuilder() {
        super("StringQueryOperatorInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public StringQueryOperatorInputCgBuilder $_addAllFields() {
        $_field("eq");
        $_field("in");
        $_field("ne");
        $_field("nin");
        $_field("regex");
        return this;
    }

    public StringQueryOperatorInputCgBuilder eq() {
        return $_field("eq");
    }

    public StringQueryOperatorInputCgBuilder eq(Consumer<CgInputFieldBuilder> options) {
        return $_field("eq", options);
    }

    public StringQueryOperatorInputCgBuilder in() {
        return $_field("in");
    }

    public StringQueryOperatorInputCgBuilder in(Consumer<CgInputFieldBuilder> options) {
        return $_field("in", options);
    }

    public StringQueryOperatorInputCgBuilder ne() {
        return $_field("ne");
    }

    public StringQueryOperatorInputCgBuilder ne(Consumer<CgInputFieldBuilder> options) {
        return $_field("ne", options);
    }

    public StringQueryOperatorInputCgBuilder nin() {
        return $_field("nin");
    }

    public StringQueryOperatorInputCgBuilder nin(Consumer<CgInputFieldBuilder> options) {
        return $_field("nin", options);
    }

    public StringQueryOperatorInputCgBuilder regex() {
        return $_field("regex");
    }

    public StringQueryOperatorInputCgBuilder regex(Consumer<CgInputFieldBuilder> options) {
        return $_field("regex", options);
    }
}
