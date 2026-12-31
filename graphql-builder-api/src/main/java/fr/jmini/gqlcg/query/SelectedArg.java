package fr.jmini.gqlcg.query;

/**
 * An argument of a field, which is a parameter of the generated method.
 *
 * @param name
 *            name in the schema
 * @param parameterName
 *            name of the Java parameter, or <code>null</code> for the default one
 * @param nonNull
 *            the parameter is required, even if it is optional in the schema
 * @param type
 *            fields of the input type, <code>null</code> for a scalar, for an enum, or for all the fields
 * @param description
 *            description of the Java parameter, or <code>null</code>
 */
public record SelectedArg(String name, String parameterName, boolean nonNull, SelectedInput type, String description) {
}
