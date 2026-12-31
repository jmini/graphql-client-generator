package fr.jmini.gqlcg.query;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Selects the fields of a type. The generated classes have one method for each field.
 * <p>
 * The names start with <code>$_</code>, which is not possible for a name of a GraphQL schema.
 */
public abstract class CgTypeBuilder<T extends CgTypeBuilder<T>> {

    private final String typeName;
    private final Map<String, SelectedField> fields = new LinkedHashMap<>();
    private final Map<String, SelectedType> possibleTypes = new LinkedHashMap<>();
    private final CgTypeHints hints = new CgTypeHints();

    protected CgTypeBuilder(String typeName) {
        this.typeName = typeName;
    }

    /** Does not change what is requested, only the generated code. */
    public T $_hints(Consumer<CgTypeHints> consumer) {
        consumer.accept(hints);
        return $_self();
    }

    public SelectedType $_build() {
        return new SelectedType(typeName, hints.className(), hints.interfaceNames(), List.copyOf(fields.values()), List.copyOf(possibleTypes.values()),
                hints.classDescription(), hints.interfaceDescriptions());
    }

    protected T $_field(String name) {
        return $_field(name, (String) null);
    }

    /** With the scalar which corrects the one of the schema. */
    protected T $_field(String name, String scalar) {
        return $_add(new SelectedField(name, null, scalar, List.of(), null, null));
    }

    protected <F extends CgFieldBuilder<F>> T $_field(String name, F field, Consumer<F> options) {
        return $_field(name, (String) null, field, options);
    }

    /** With the scalar which corrects the one of the schema. A hint can give another one. */
    protected <F extends CgFieldBuilder<F>> T $_field(String name, String scalar, F field, Consumer<F> options) {
        options.accept(field);
        return $_add(field.build(name, null, scalar, null, null));
    }

    protected <S extends CgTypeBuilder<S>> T $_field(String name, S type, Consumer<S> selection) {
        selection.accept(type);
        return $_field(name, type);
    }

    protected T $_field(String name, CgTypeBuilder<?> type) {
        return $_add(new SelectedField(name, type.$_alias(), null, List.of(), type.$_build(), type.$_description()));
    }

    protected <S extends CgTypeBuilder<S>, F extends CgFieldBuilder<F>> T $_field(String name, S type, Consumer<S> selection, F field, Consumer<F> options) {
        selection.accept(type);
        return $_field(name, type, field, options);
    }

    protected <F extends CgFieldBuilder<F>> T $_field(String name, CgTypeBuilder<?> type, F field, Consumer<F> options) {
        options.accept(field);
        return $_add(field.build(name, type.$_alias(), null, type.$_build(), type.$_description()));
    }

    protected <S extends CgTypeBuilder<S>> T $_on(S type, Consumer<S> selection) {
        selection.accept(type);
        return $_on(type);
    }

    protected T $_on(CgTypeBuilder<?> type) {
        SelectedType selected = type.$_build();
        if (possibleTypes.putIfAbsent(selected.typeName(), selected) != null) {
            throw new IllegalStateException("'" + selected.typeName() + "' is selected twice in '" + typeName + "'");
        }
        return $_self();
    }

    private String $_alias() {
        return hints.alias();
    }

    private String $_description() {
        return hints.description();
    }

    private T $_add(SelectedField field) {
        SelectedField other = fields.putIfAbsent(field.responseName(), field);
        if (other != null && !other.equals(field)) {
            throw new IllegalStateException("'" + field.responseName() + "' is selected twice in '" + typeName + "', give one of them a name with $_hints(h -> h.alias(..))");
        }
        return $_self();
    }

    @SuppressWarnings("unchecked")
    private T $_self() {
        return (T) this;
    }
}
