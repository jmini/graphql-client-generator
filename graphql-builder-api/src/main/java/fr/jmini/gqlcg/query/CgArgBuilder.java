package fr.jmini.gqlcg.query;

import java.util.function.Consumer;

/** Options of an argument. */
public final class CgArgBuilder {

    private final String name;
    private final CgArgHints hints = new CgArgHints();

    CgArgBuilder(String name) {
        this.name = name;
    }

    /** Does not change what is requested, only the generated code. */
    public CgArgBuilder $_hints(Consumer<CgArgHints> consumer) {
        consumer.accept(hints);
        return this;
    }

    SelectedArg build(SelectedInput type) {
        return new SelectedArg(name, hints.parameterName(), hints.isNonNull(), type, hints.description());
    }
}
