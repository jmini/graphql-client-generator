package fr.jmini.gqlcg.query;

/** How an argument is written in the generated code. */
public final class CgArgHints {

    private String parameterName;
    private boolean nonNull;
    private String description;

    /** Name of the parameter in the generated method. */
    public CgArgHints parameterName(String value) {
        this.parameterName = value;
        return this;
    }

    String parameterName() {
        return parameterName;
    }

    /** Description of the parameter in the Javadoc of the generated method, which has none by default. */
    public CgArgHints description(String value) {
        this.description = value;
        return this;
    }

    String description() {
        return description;
    }

    /** The parameter is required, even if the argument is optional in the schema. */
    public CgArgHints nonNull() {
        this.nonNull = true;
        return this;
    }

    boolean isNonNull() {
        return nonNull;
    }
}
