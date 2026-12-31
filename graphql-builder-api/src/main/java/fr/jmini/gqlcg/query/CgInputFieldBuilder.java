package fr.jmini.gqlcg.query;

import java.util.List;
import java.util.function.Consumer;

/** Options of a field of an input type. */
public final class CgInputFieldBuilder {

    private final String name;
    private final CgInputFieldHints hints = new CgInputFieldHints();

    CgInputFieldBuilder(String name) {
        this.name = name;
    }

    /** Does not change the schema, only the generated code. */
    public CgInputFieldBuilder $_hints(Consumer<CgInputFieldHints> consumer) {
        consumer.accept(hints);
        return this;
    }

    SelectedInputField build(List<SelectedInput> types) {
        return new SelectedInputField(name, hints.isNullable(), hints.scalar(), types, hints.description());
    }
}
