package fr.jmini.gqlcg.query;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Options and arguments of a field. The generated classes have one method for each argument.
 * <p>
 * The names start with <code>$_</code>, which is not possible for a name of a GraphQL schema.
 */
public abstract class CgFieldBuilder<F extends CgFieldBuilder<F>> {

    private final Map<String, SelectedArg> args = new LinkedHashMap<>();
    private final CgFieldHints hints = new CgFieldHints();

    /** Does not change what is requested, only the generated code. */
    public F $_hints(Consumer<CgFieldHints> consumer) {
        consumer.accept(hints);
        return $_self();
    }

    protected F $_arg(String name) {
        args.putIfAbsent(name, new SelectedArg(name, null, false, null, null));
        return $_self();
    }

    protected F $_arg(String name, Consumer<CgArgBuilder> options) {
        return $_arg(name, null, options);
    }

    protected <S extends CgInputBuilder<S>> F $_arg(String name, S type, Consumer<S> selection) {
        return $_arg(name, type, selection, options -> {
        });
    }

    protected <S extends CgInputBuilder<S>> F $_arg(String name, S type, Consumer<S> selection, Consumer<CgArgBuilder> options) {
        selection.accept(type);
        return $_arg(name, type.$_build(), options);
    }

    private F $_arg(String name, SelectedInput type, Consumer<CgArgBuilder> options) {
        CgArgBuilder arg = new CgArgBuilder(name);
        options.accept(arg);
        args.put(name, arg.build(type));
        return $_self();
    }

    SelectedField build(String name, String defaultAlias, String defaultScalar, SelectedType type, String defaultDescription) {
        String alias = hints.alias();
        String scalar = hints.scalar();
        String description = hints.description();
        return new SelectedField(name, alias == null ? defaultAlias : alias, scalar == null ? defaultScalar : scalar, List.copyOf(args.values()), type,
                description == null ? defaultDescription : description);
    }

    @SuppressWarnings("unchecked")
    private F $_self() {
        return (F) this;
    }

    /** For a field without argument. */
    public static final class WithoutArgs extends CgFieldBuilder<WithoutArgs> {
    }
}
