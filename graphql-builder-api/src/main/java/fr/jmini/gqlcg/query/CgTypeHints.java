package fr.jmini.gqlcg.query;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/** How a selection is written in the generated code. */
public final class CgTypeHints {

    private String alias;
    private String className;
    private String classDescription;
    private String description;
    private final Set<String> interfaceNames = new TreeSet<>();
    private final Map<String, String> interfaceDescriptions = new TreeMap<>();

    /** Name of the field in the response and in the Java code. For an operation, it is the name of the method. Same as the hint of the field. */
    public CgTypeHints alias(String value) {
        this.alias = value;
        return this;
    }

    String alias() {
        return alias;
    }

    /** Javadoc of the field in the Java code, instead of the description of the schema. For an operation, it is the Javadoc of the method. Same as the hint of the field. */
    public CgTypeHints description(String value) {
        this.description = value;
        return this;
    }

    String description() {
        return description;
    }

    /** Name of the Java class. Without it, the classes of the same type with different fields are numbered: <code>City</code>, <code>City2</code>. */
    public CgTypeHints className(String value) {
        this.className = value;
        return this;
    }

    String className() {
        return className;
    }

    /** Javadoc of the Java class, instead of the description of the schema. */
    public CgTypeHints classDescription(String value) {
        this.classDescription = value;
        return this;
    }

    String classDescription() {
        return classDescription;
    }

    /**
     * Interface of the Java class. It can be called several times.
     * <p>
     * An interface with a simple name is generated: it has the getters which all its classes have. A qualified name is an existing interface.
     */
    public CgTypeHints interfaceName(String value) {
        this.interfaceNames.add(value);
        return this;
    }

    /** Same as {@link #interfaceName(String)}, with the Javadoc of the generated interface. One of its classes is enough to give it. */
    public CgTypeHints interfaceName(String value, String description) {
        this.interfaceDescriptions.put(value, description);
        return interfaceName(value);
    }

    Set<String> interfaceNames() {
        return interfaceNames;
    }

    Map<String, String> interfaceDescriptions() {
        return interfaceDescriptions;
    }
}
