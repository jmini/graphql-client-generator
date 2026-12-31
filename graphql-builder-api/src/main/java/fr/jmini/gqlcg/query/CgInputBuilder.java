package fr.jmini.gqlcg.query;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Selects the fields of an input type, which are the ones of the generated class. The generated classes have one method for each field.
 * <p>
 * Without any field, the class has all of them. The required fields are always added.
 * <p>
 * A field with an object can be selected several times, for a value which has one of the selections. They need a common interface.
 */
public abstract class CgInputBuilder<T extends CgInputBuilder<T>> {

    private final String typeName;
    private final Map<String, SelectedInputField> fields = new LinkedHashMap<>();
    private final CgInputHints hints = new CgInputHints();

    protected CgInputBuilder(String typeName) {
        this.typeName = typeName;
    }

    /** Does not change what is sent, only the generated code. */
    public T $_hints(Consumer<CgInputHints> consumer) {
        consumer.accept(hints);
        return $_self();
    }

    public SelectedInput $_build() {
        return new SelectedInput(typeName, hints.className(), hints.interfaceNames(), List.copyOf(fields.values()), hints.classDescription(), hints.interfaceDescriptions());
    }

    protected T $_field(String name) {
        fields.putIfAbsent(name, new SelectedInputField(name, false, null, List.of(), null));
        return $_self();
    }

    protected T $_field(String name, Consumer<CgInputFieldBuilder> options) {
        return $_field(name, null, options);
    }

    protected <S extends CgInputBuilder<S>> T $_field(String name, S type, Consumer<S> selection) {
        return $_field(name, type, selection, options -> {
        });
    }

    protected <S extends CgInputBuilder<S>> T $_field(String name, S type, Consumer<S> selection, Consumer<CgInputFieldBuilder> options) {
        selection.accept(type);
        return $_field(name, type.$_build(), options);
    }

    private T $_field(String name, SelectedInput type, Consumer<CgInputFieldBuilder> options) {
        CgInputFieldBuilder field = new CgInputFieldBuilder(name);
        options.accept(field);
        List<SelectedInput> types = new ArrayList<>();
        SelectedInputField previous = fields.get(name);
        if (previous != null) {
            types.addAll(previous.types());
        }
        if (type != null) {
            types.add(type);
        }
        fields.put(name, field.build(types));
        return $_self();
    }

    @SuppressWarnings("unchecked")
    private T $_self() {
        return (T) this;
    }
}
