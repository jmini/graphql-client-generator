package fr.jmini.gqlcg.query;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * What a query selects in an object, an interface or a union.
 *
 * @param typeName
 *            name in the schema
 * @param className
 *            name of the Java class, or <code>null</code> for a default name
 * @param interfaceNames
 *            interfaces of the Java class, see {@link CgTypeHints#interfaceName(String)}
 * @param fields
 *            selected fields
 * @param possibleTypes
 *            what is selected for each object type (<code>... on City</code>), for an interface or a union
 * @param classDescription
 *            Javadoc of the Java class, or <code>null</code> for the description of the schema
 * @param interfaceDescriptions
 *            Javadoc of the generated interfaces, by name
 */
public record SelectedType(String typeName, String className, Set<String> interfaceNames, List<SelectedField> fields, List<SelectedType> possibleTypes, String classDescription,
        Map<String, String> interfaceDescriptions) {

    public SelectedType {
        interfaceNames = Set.copyOf(interfaceNames);
        fields = List.copyOf(fields);
        possibleTypes = List.copyOf(possibleTypes);
        interfaceDescriptions = Map.copyOf(interfaceDescriptions);
    }
}
