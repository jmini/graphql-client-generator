package fr.jmini.gqlcg.query;

/** How a field of an input type is written in the generated code. */
public final class CgInputFieldHints {

    private boolean nullable;
    private String scalar;
    private String description;

    /** Sends <code>null</code> when the field has no value, for example to remove a date. Without it, the field is not sent. */
    public CgInputFieldHints nullable() {
        this.nullable = true;
        return this;
    }

    boolean isNullable() {
        return nullable;
    }

    /** Javadoc of the field in the Java code, instead of the description of the schema. */
    public CgInputFieldHints description(String value) {
        this.description = value;
        return this;
    }

    String description() {
        return description;
    }

    /** Name of another scalar of the schema, when the one of the field is wrong. */
    public CgInputFieldHints scalar(String value) {
        this.scalar = value;
        return this;
    }

    String scalar() {
        return scalar;
    }
}
