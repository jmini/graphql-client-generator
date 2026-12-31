package fr.jmini.gqlcg.query;

/** How a field is written in the generated code. */
public final class CgFieldHints {

    private String alias;
    private String scalar;
    private String description;

    /** Name of the field in the response and in the Java code. For an operation, it is the name of the method. */
    public CgFieldHints alias(String value) {
        this.alias = value;
        return this;
    }

    String alias() {
        return alias;
    }

    /** Javadoc of the field in the Java code, instead of the description of the schema. For an operation, it is the Javadoc of the method. */
    public CgFieldHints description(String value) {
        this.description = value;
        return this;
    }

    String description() {
        return description;
    }

    /** Name of another scalar of the schema, when the one of the field is wrong. */
    public CgFieldHints scalar(String value) {
        this.scalar = value;
        return this;
    }

    String scalar() {
        return scalar;
    }
}
