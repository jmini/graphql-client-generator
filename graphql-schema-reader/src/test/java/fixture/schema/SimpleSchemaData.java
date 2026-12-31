package fixture.schema;

import java.util.Arrays;

import fr.jmini.gql.schema.model.Field;
import fr.jmini.gql.schema.model.InputValue;
import fr.jmini.gql.schema.model.Kind;
import fr.jmini.gql.schema.model.QueryType;
import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gql.schema.model.Type;
import fr.jmini.gql.schema.model.TypeRef;

public class SimpleSchemaData {

    public static Schema createSchema() {
        QueryType queryType001 = new QueryType();
        queryType001.setName("Query");
        TypeRef type001 = new TypeRef();
        type001.setKind(Kind.SCALAR);
        type001.setName("String");
        InputValue args001 = new InputValue();
        args001.setName("name");
        args001.setType(type001);
        args001.setDefaultValue("\"World\"");
        TypeRef type002 = new TypeRef();
        type002.setKind(Kind.SCALAR);
        type002.setName("String");
        Field fields001 = new Field();
        fields001.setName("sayHello");
        fields001.setDescription("Say hello");
        fields001.setArgs(Arrays.asList( //
                args001));
        fields001.setType(type002);
        fields001.setIsDeprecated(false);
        Type types001 = new Type();
        types001.setKind(Kind.OBJECT);
        types001.setName("Query");
        types001.setDescription("Query root");
        types001.setFields(Arrays.asList( //
                fields001));
        types001.setInterfaces(Arrays.asList());
        Type types002 = new Type();
        types002.setKind(Kind.SCALAR);
        types002.setName("String");
        types002.setDescription("Built-in String");
        Schema schema = new Schema();
        schema.setDescription("Very simple schema");
        schema.setQueryType(queryType001);
        schema.setTypes(Arrays.asList( //
                types001, //
                types002));
        return schema;
    }
}
