package fr.jmini.gqlcg.query;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The fields of an input type which the generated class has.
 *
 * @param typeName
 *            name in the schema
 * @param className
 *            name of the Java class, or <code>null</code> for a default name
 * @param interfaceNames
 *            interfaces of the Java class, see {@link CgInputHints#interfaceName(String)}
 * @param fields
 *            selected fields, empty for all of them. The required ones can be missing: they are always added
 * @param classDescription
 *            Javadoc of the Java class, or <code>null</code> for the description of the schema
 * @param interfaceDescriptions
 *            Javadoc of the generated interfaces, by name
 */
public record SelectedInput(String typeName, String className, Set<String> interfaceNames, List<SelectedInputField> fields, String classDescription,
        Map<String, String> interfaceDescriptions) {

    public SelectedInput {
        interfaceNames = Set.copyOf(interfaceNames);
        fields = List.copyOf(fields);
        interfaceDescriptions = Map.copyOf(interfaceDescriptions);
    }
}
