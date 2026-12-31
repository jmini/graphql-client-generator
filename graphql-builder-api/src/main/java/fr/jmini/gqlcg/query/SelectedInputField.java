package fr.jmini.gqlcg.query;

import java.util.List;

/**
 * A field of an input type.
 *
 * @param name
 *            name in the schema
 * @param nullable
 *            sends <code>null</code> when the field has no value
 * @param scalar
 *            name of the scalar, or <code>null</code> for the one of the schema
 * @param types
 *            what is selected in the value, empty for a scalar, for an enum, or for all the fields. With several ones, the value has one of them
 * @param description
 *            Javadoc of the field, or <code>null</code> for the description of the schema
 */
public record SelectedInputField(String name, boolean nullable, String scalar, List<SelectedInput> types, String description) {

    public SelectedInputField {
        types = List.copyOf(types);
    }
}
