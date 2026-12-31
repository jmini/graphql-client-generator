package fr.jmini.gqlcg.query;

import java.util.List;

/**
 * A field of a query.
 *
 * @param name
 *            name in the schema
 * @param alias
 *            name in the response and in the Java code, or <code>null</code> for the name in the schema
 * @param scalar
 *            name of the scalar, or <code>null</code> for the one of the schema
 * @param args
 *            selected arguments. The required ones can be missing: they are always added
 * @param type
 *            what is selected in the value, <code>null</code> for a scalar or an enum
 * @param description
 *            Javadoc of the field or of the operation, or <code>null</code> for the description of the schema
 */
public record SelectedField(String name, String alias, String scalar, List<SelectedArg> args, SelectedType type, String description) {

    public SelectedField {
        args = List.copyOf(args);
    }

    public String responseName() {
        return alias == null ? name : alias;
    }
}
