package fr.jmini.gqlcg.query;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/** How an input type is written in the generated code. */
public final class CgInputHints {

    private String className;
    private String classDescription;
    private final Set<String> interfaceNames = new TreeSet<>();
    private final Map<String, String> interfaceDescriptions = new TreeMap<>();

    /** Name of the Java class. Without it, the classes of the same type with different fields are numbered. */
    public CgInputHints className(String value) {
        this.className = value;
        return this;
    }

    String className() {
        return className;
    }

    /** Javadoc of the Java class, instead of the description of the schema. */
    public CgInputHints classDescription(String value) {
        this.classDescription = value;
        return this;
    }

    String classDescription() {
        return classDescription;
    }

    /**
     * Interface of the Java class. It can be called several times.
     * <p>
     * An interface with a simple name is generated: it has the getters and the setters which all its classes have. A qualified name is an existing interface.
     */
    public CgInputHints interfaceName(String value) {
        this.interfaceNames.add(value);
        return this;
    }

    /** Same as {@link #interfaceName(String)}, with the Javadoc of the generated interface. One of its classes is enough to give it. */
    public CgInputHints interfaceName(String value, String description) {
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
