package fixture.schema;

import java.util.Arrays;

import fr.jmini.gql.schema.model.Directive;
import fr.jmini.gql.schema.model.EnumValue;
import fr.jmini.gql.schema.model.Field;
import fr.jmini.gql.schema.model.InputValue;
import fr.jmini.gql.schema.model.Kind;
import fr.jmini.gql.schema.model.MutationType;
import fr.jmini.gql.schema.model.QueryType;
import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gql.schema.model.Type;
import fr.jmini.gql.schema.model.TypeRef;

public class SuperheroesSchemaData {

    public static Schema createSchema() {
        QueryType queryType001 = new QueryType();
        queryType001.setName("Query");
        MutationType mutationType001 = new MutationType();
        mutationType001.setName("Mutation");
        TypeRef possibleTypes001 = new TypeRef();
        possibleTypes001.setKind(Kind.OBJECT);
        possibleTypes001.setName("Attribute");
        TypeRef possibleTypes002 = new TypeRef();
        possibleTypes002.setKind(Kind.OBJECT);
        possibleTypes002.setName("Superpower");
        Type types001 = new Type();
        types001.setKind(Kind.UNION);
        types001.setName("Ability");
        types001.setDescription("An ability that a superhero possesses, which can be either a superpower or a general attribute");
        types001.setPossibleTypes(Arrays.asList( //
                possibleTypes001, //
                possibleTypes002));
        TypeRef type001 = new TypeRef();
        type001.setKind(Kind.SCALAR);
        type001.setName("String");
        Field fields001 = new Field();
        fields001.setName("motivation");
        fields001.setDescription("Explanation why the rating is given");
        fields001.setArgs(Arrays.asList());
        fields001.setType(type001);
        fields001.setIsDeprecated(false);
        TypeRef type002 = new TypeRef();
        type002.setKind(Kind.SCALAR);
        type002.setName("String");
        Field fields002 = new Field();
        fields002.setName("name");
        fields002.setDescription("Attribute name (e.g. intelligence, strength, speed ...) that describes a superhero");
        fields002.setArgs(Arrays.asList());
        fields002.setType(type002);
        fields002.setIsDeprecated(false);
        TypeRef type003 = new TypeRef();
        type003.setKind(Kind.SCALAR);
        type003.setName("Int");
        Field fields003 = new Field();
        fields003.setName("rating");
        fields003.setDescription("Value from 0-100 indicating their rating for that particular attribute");
        fields003.setArgs(Arrays.asList());
        fields003.setType(type003);
        fields003.setIsDeprecated(false);
        Type types002 = new Type();
        types002.setKind(Kind.OBJECT);
        types002.setName("Attribute");
        types002.setDescription("A general attribute that a superhero possesses");
        types002.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003));
        types002.setInterfaces(Arrays.asList());
        Type types003 = new Type();
        types003.setKind(Kind.SCALAR);
        types003.setName("BigDecimal");
        types003.setDescription("Scalar for BigDecimal");
        Type types004 = new Type();
        types004.setKind(Kind.SCALAR);
        types004.setName("BigInteger");
        types004.setDescription("Scalar for BigInteger");
        Type types005 = new Type();
        types005.setKind(Kind.SCALAR);
        types005.setName("Boolean");
        types005.setDescription("Built-in Boolean");
        TypeRef type004 = new TypeRef();
        type004.setKind(Kind.SCALAR);
        type004.setName("String");
        Field fields004 = new Field();
        fields004.setName("name");
        fields004.setDescription("The name of the city");
        fields004.setArgs(Arrays.asList());
        fields004.setType(type004);
        fields004.setIsDeprecated(false);
        TypeRef type005 = new TypeRef();
        type005.setKind(Kind.SCALAR);
        type005.setName("String");
        Field fields005 = new Field();
        fields005.setName("symbol");
        fields005.setDescription("A short abbreviation or symbolic representation of the city");
        fields005.setArgs(Arrays.asList());
        fields005.setType(type005);
        fields005.setIsDeprecated(false);
        TypeRef ofType001 = new TypeRef();
        ofType001.setKind(Kind.OBJECT);
        ofType001.setName("Superhero");
        TypeRef type006 = new TypeRef();
        type006.setKind(Kind.LIST);
        type006.setOfType(ofType001);
        Field fields006 = new Field();
        fields006.setName("superheroes");
        fields006.setArgs(Arrays.asList());
        fields006.setType(type006);
        fields006.setIsDeprecated(false);
        Type types006 = new Type();
        types006.setKind(Kind.OBJECT);
        types006.setName("City");
        types006.setDescription("City where a superhero is located or operates");
        types006.setFields(Arrays.asList( //
                fields004, //
                fields005, //
                fields006));
        types006.setInterfaces(Arrays.asList());
        TypeRef type007 = new TypeRef();
        type007.setKind(Kind.SCALAR);
        type007.setName("String");
        InputValue inputFields001 = new InputValue();
        inputFields001.setName("name");
        inputFields001.setDescription("The name of the city");
        inputFields001.setIsDeprecated(false);
        inputFields001.setType(type007);
        TypeRef type008 = new TypeRef();
        type008.setKind(Kind.SCALAR);
        type008.setName("String");
        InputValue inputFields002 = new InputValue();
        inputFields002.setName("symbol");
        inputFields002.setDescription("A short abbreviation or symbolic representation of the city");
        inputFields002.setIsDeprecated(false);
        inputFields002.setType(type008);
        Type types007 = new Type();
        types007.setKind(Kind.INPUT_OBJECT);
        types007.setName("CityInput");
        types007.setDescription("City where a superhero is located or operates");
        types007.setInputFields(Arrays.asList( //
                inputFields001, //
                inputFields002));
        EnumValue enumValues001 = new EnumValue();
        enumValues001.setName("FEMALE");
        enumValues001.setDescription("Female");
        enumValues001.setIsDeprecated(false);
        EnumValue enumValues002 = new EnumValue();
        enumValues002.setName("MALE");
        enumValues002.setDescription("Male");
        enumValues002.setIsDeprecated(false);
        EnumValue enumValues003 = new EnumValue();
        enumValues003.setName("NOT_APPLICABLE");
        enumValues003.setDescription("Not applicable or unknown");
        enumValues003.setIsDeprecated(false);
        Type types008 = new Type();
        types008.setKind(Kind.ENUM);
        types008.setName("Gender");
        types008.setDescription("Gender of a superhero");
        types008.setEnumValues(Arrays.asList( //
                enumValues001, //
                enumValues002, //
                enumValues003));
        Type types009 = new Type();
        types009.setKind(Kind.SCALAR);
        types009.setName("Int");
        types009.setDescription("Scalar for Int");
        TypeRef type009 = new TypeRef();
        type009.setKind(Kind.INPUT_OBJECT);
        type009.setName("SuperheroInput");
        InputValue args001 = new InputValue();
        args001.setName("superhero");
        args001.setIsDeprecated(false);
        args001.setType(type009);
        TypeRef type010 = new TypeRef();
        type010.setKind(Kind.OBJECT);
        type010.setName("Superhero");
        Field fields007 = new Field();
        fields007.setName("createSuperhero");
        fields007.setArgs(Arrays.asList( //
                args001));
        fields007.setType(type010);
        fields007.setIsDeprecated(false);
        Type types010 = new Type();
        types010.setKind(Kind.OBJECT);
        types010.setName("Mutation");
        types010.setDescription("Mutation root");
        types010.setFields(Arrays.asList( //
                fields007));
        types010.setInterfaces(Arrays.asList());
        TypeRef ofType002 = new TypeRef();
        ofType002.setKind(Kind.SCALAR);
        ofType002.setName("Int");
        TypeRef type011 = new TypeRef();
        type011.setKind(Kind.NON_NULL);
        type011.setOfType(ofType002);
        InputValue args002 = new InputValue();
        args002.setName("cityId");
        args002.setIsDeprecated(false);
        args002.setType(type011);
        TypeRef type012 = new TypeRef();
        type012.setKind(Kind.OBJECT);
        type012.setName("City");
        Field fields008 = new Field();
        fields008.setName("city");
        fields008.setDescription("Get a City.");
        fields008.setArgs(Arrays.asList( //
                args002));
        fields008.setType(type012);
        fields008.setIsDeprecated(false);
        TypeRef ofType003 = new TypeRef();
        ofType003.setKind(Kind.OBJECT);
        ofType003.setName("City");
        TypeRef type013 = new TypeRef();
        type013.setKind(Kind.LIST);
        type013.setOfType(ofType003);
        Field fields009 = new Field();
        fields009.setName("allCities");
        fields009.setDescription("Get all cities.");
        fields009.setArgs(Arrays.asList());
        fields009.setType(type013);
        fields009.setIsDeprecated(false);
        TypeRef ofType004 = new TypeRef();
        ofType004.setKind(Kind.SCALAR);
        ofType004.setName("Int");
        TypeRef type014 = new TypeRef();
        type014.setKind(Kind.NON_NULL);
        type014.setOfType(ofType004);
        InputValue args003 = new InputValue();
        args003.setName("heroId");
        args003.setIsDeprecated(false);
        args003.setType(type014);
        TypeRef type015 = new TypeRef();
        type015.setKind(Kind.OBJECT);
        type015.setName("Superhero");
        Field fields010 = new Field();
        fields010.setName("superhero");
        fields010.setDescription("Get a super hero.");
        fields010.setArgs(Arrays.asList( //
                args003));
        fields010.setType(type015);
        fields010.setIsDeprecated(false);
        TypeRef ofType005 = new TypeRef();
        ofType005.setKind(Kind.OBJECT);
        ofType005.setName("Superhero");
        TypeRef type016 = new TypeRef();
        type016.setKind(Kind.LIST);
        type016.setOfType(ofType005);
        Field fields011 = new Field();
        fields011.setName("allSuperheroes");
        fields011.setDescription("Get all superheroes.");
        fields011.setArgs(Arrays.asList());
        fields011.setType(type016);
        fields011.setIsDeprecated(false);
        Type types011 = new Type();
        types011.setKind(Kind.OBJECT);
        types011.setName("Query");
        types011.setDescription("Query root");
        types011.setFields(Arrays.asList( //
                fields008, //
                fields009, //
                fields010, //
                fields011));
        types011.setInterfaces(Arrays.asList());
        Type types012 = new Type();
        types012.setKind(Kind.SCALAR);
        types012.setName("String");
        types012.setDescription("Built-in String");
        TypeRef ofType006 = new TypeRef();
        ofType006.setKind(Kind.UNION);
        ofType006.setName("Ability");
        TypeRef type017 = new TypeRef();
        type017.setKind(Kind.LIST);
        type017.setOfType(ofType006);
        Field fields012 = new Field();
        fields012.setName("abilities");
        fields012.setDescription("A list of abilities the superhero possesses, which can be superpowers or general attributes");
        fields012.setArgs(Arrays.asList());
        fields012.setType(type017);
        fields012.setIsDeprecated(false);
        TypeRef type018 = new TypeRef();
        type018.setKind(Kind.OBJECT);
        type018.setName("City");
        Field fields013 = new Field();
        fields013.setName("city");
        fields013.setDescription("The city where the superhero is based or operates");
        fields013.setArgs(Arrays.asList());
        fields013.setType(type018);
        fields013.setIsDeprecated(false);
        TypeRef type019 = new TypeRef();
        type019.setKind(Kind.ENUM);
        type019.setName("Gender");
        Field fields014 = new Field();
        fields014.setName("gender");
        fields014.setDescription("The gender of the superhero");
        fields014.setArgs(Arrays.asList());
        fields014.setType(type019);
        fields014.setIsDeprecated(false);
        TypeRef type020 = new TypeRef();
        type020.setKind(Kind.SCALAR);
        type020.setName("String");
        Field fields015 = new Field();
        fields015.setName("name");
        fields015.setDescription("The name of the superhero");
        fields015.setArgs(Arrays.asList());
        fields015.setType(type020);
        fields015.setIsDeprecated(false);
        Type types013 = new Type();
        types013.setKind(Kind.OBJECT);
        types013.setName("Superhero");
        types013.setDescription("Representation of a Superhero");
        types013.setFields(Arrays.asList( //
                fields012, //
                fields013, //
                fields014, //
                fields015));
        types013.setInterfaces(Arrays.asList());
        TypeRef type021 = new TypeRef();
        type021.setKind(Kind.INPUT_OBJECT);
        type021.setName("CityInput");
        InputValue inputFields003 = new InputValue();
        inputFields003.setName("city");
        inputFields003.setDescription("The city where the superhero is based or operates");
        inputFields003.setIsDeprecated(false);
        inputFields003.setType(type021);
        TypeRef type022 = new TypeRef();
        type022.setKind(Kind.ENUM);
        type022.setName("Gender");
        InputValue inputFields004 = new InputValue();
        inputFields004.setName("gender");
        inputFields004.setDescription("The gender of the superhero");
        inputFields004.setIsDeprecated(false);
        inputFields004.setType(type022);
        TypeRef type023 = new TypeRef();
        type023.setKind(Kind.SCALAR);
        type023.setName("String");
        InputValue inputFields005 = new InputValue();
        inputFields005.setName("name");
        inputFields005.setDescription("The name of the superhero");
        inputFields005.setIsDeprecated(false);
        inputFields005.setType(type023);
        Type types014 = new Type();
        types014.setKind(Kind.INPUT_OBJECT);
        types014.setName("SuperheroInput");
        types014.setDescription("Representation of a Superhero");
        types014.setInputFields(Arrays.asList( //
                inputFields003, //
                inputFields004, //
                inputFields005));
        TypeRef type024 = new TypeRef();
        type024.setKind(Kind.SCALAR);
        type024.setName("String");
        Field fields016 = new Field();
        fields016.setName("name");
        fields016.setDescription("The name of the superpower that a superherow has");
        fields016.setArgs(Arrays.asList());
        fields016.setType(type024);
        fields016.setIsDeprecated(false);
        Type types015 = new Type();
        types015.setKind(Kind.OBJECT);
        types015.setName("Superpower");
        types015.setDescription("A superpower that a superhero possesses");
        types015.setFields(Arrays.asList( //
                fields016));
        types015.setInterfaces(Arrays.asList());
        TypeRef ofType007 = new TypeRef();
        ofType007.setKind(Kind.SCALAR);
        ofType007.setName("String");
        TypeRef type025 = new TypeRef();
        type025.setKind(Kind.NON_NULL);
        type025.setOfType(ofType007);
        Field fields017 = new Field();
        fields017.setName("name");
        fields017.setDescription("The __Directive type represents a Directive that a server supports.");
        fields017.setArgs(Arrays.asList());
        fields017.setType(type025);
        fields017.setIsDeprecated(false);
        TypeRef type026 = new TypeRef();
        type026.setKind(Kind.SCALAR);
        type026.setName("String");
        Field fields018 = new Field();
        fields018.setName("description");
        fields018.setArgs(Arrays.asList());
        fields018.setType(type026);
        fields018.setIsDeprecated(false);
        TypeRef ofType008 = new TypeRef();
        ofType008.setKind(Kind.SCALAR);
        ofType008.setName("Boolean");
        TypeRef type027 = new TypeRef();
        type027.setKind(Kind.NON_NULL);
        type027.setOfType(ofType008);
        Field fields019 = new Field();
        fields019.setName("isRepeatable");
        fields019.setArgs(Arrays.asList());
        fields019.setType(type027);
        fields019.setIsDeprecated(false);
        TypeRef ofType011 = new TypeRef();
        ofType011.setKind(Kind.ENUM);
        ofType011.setName("__DirectiveLocation");
        TypeRef ofType010 = new TypeRef();
        ofType010.setKind(Kind.NON_NULL);
        ofType010.setOfType(ofType011);
        TypeRef ofType009 = new TypeRef();
        ofType009.setKind(Kind.LIST);
        ofType009.setOfType(ofType010);
        TypeRef type028 = new TypeRef();
        type028.setKind(Kind.NON_NULL);
        type028.setOfType(ofType009);
        Field fields020 = new Field();
        fields020.setName("locations");
        fields020.setArgs(Arrays.asList());
        fields020.setType(type028);
        fields020.setIsDeprecated(false);
        TypeRef type029 = new TypeRef();
        type029.setKind(Kind.SCALAR);
        type029.setName("Boolean");
        InputValue args004 = new InputValue();
        args004.setName("includeDeprecated");
        args004.setIsDeprecated(false);
        args004.setType(type029);
        args004.setDefaultValue("false");
        TypeRef ofType014 = new TypeRef();
        ofType014.setKind(Kind.OBJECT);
        ofType014.setName("__InputValue");
        TypeRef ofType013 = new TypeRef();
        ofType013.setKind(Kind.NON_NULL);
        ofType013.setOfType(ofType014);
        TypeRef ofType012 = new TypeRef();
        ofType012.setKind(Kind.LIST);
        ofType012.setOfType(ofType013);
        TypeRef type030 = new TypeRef();
        type030.setKind(Kind.NON_NULL);
        type030.setOfType(ofType012);
        Field fields021 = new Field();
        fields021.setName("args");
        fields021.setArgs(Arrays.asList( //
                args004));
        fields021.setType(type030);
        fields021.setIsDeprecated(false);
        Type types016 = new Type();
        types016.setKind(Kind.OBJECT);
        types016.setName("__Directive");
        types016.setFields(Arrays.asList( //
                fields017, //
                fields018, //
                fields019, //
                fields020, //
                fields021));
        types016.setInterfaces(Arrays.asList());
        EnumValue enumValues004 = new EnumValue();
        enumValues004.setName("QUERY");
        enumValues004.setDescription("Indicates the directive is valid on queries.");
        enumValues004.setIsDeprecated(false);
        EnumValue enumValues005 = new EnumValue();
        enumValues005.setName("MUTATION");
        enumValues005.setDescription("Indicates the directive is valid on mutations.");
        enumValues005.setIsDeprecated(false);
        EnumValue enumValues006 = new EnumValue();
        enumValues006.setName("SUBSCRIPTION");
        enumValues006.setDescription("Indicates the directive is valid on subscriptions.");
        enumValues006.setIsDeprecated(false);
        EnumValue enumValues007 = new EnumValue();
        enumValues007.setName("FIELD");
        enumValues007.setDescription("Indicates the directive is valid on fields.");
        enumValues007.setIsDeprecated(false);
        EnumValue enumValues008 = new EnumValue();
        enumValues008.setName("FRAGMENT_DEFINITION");
        enumValues008.setDescription("Indicates the directive is valid on fragment definitions.");
        enumValues008.setIsDeprecated(false);
        EnumValue enumValues009 = new EnumValue();
        enumValues009.setName("FRAGMENT_SPREAD");
        enumValues009.setDescription("Indicates the directive is valid on fragment spreads.");
        enumValues009.setIsDeprecated(false);
        EnumValue enumValues010 = new EnumValue();
        enumValues010.setName("INLINE_FRAGMENT");
        enumValues010.setDescription("Indicates the directive is valid on inline fragments.");
        enumValues010.setIsDeprecated(false);
        EnumValue enumValues011 = new EnumValue();
        enumValues011.setName("VARIABLE_DEFINITION");
        enumValues011.setDescription("Indicates the directive is valid on variable definitions.");
        enumValues011.setIsDeprecated(false);
        EnumValue enumValues012 = new EnumValue();
        enumValues012.setName("SCHEMA");
        enumValues012.setDescription("Indicates the directive is valid on a schema SDL definition.");
        enumValues012.setIsDeprecated(false);
        EnumValue enumValues013 = new EnumValue();
        enumValues013.setName("SCALAR");
        enumValues013.setDescription("Indicates the directive is valid on a scalar SDL definition.");
        enumValues013.setIsDeprecated(false);
        EnumValue enumValues014 = new EnumValue();
        enumValues014.setName("OBJECT");
        enumValues014.setDescription("Indicates the directive is valid on an object SDL definition.");
        enumValues014.setIsDeprecated(false);
        EnumValue enumValues015 = new EnumValue();
        enumValues015.setName("FIELD_DEFINITION");
        enumValues015.setDescription("Indicates the directive is valid on a field SDL definition.");
        enumValues015.setIsDeprecated(false);
        EnumValue enumValues016 = new EnumValue();
        enumValues016.setName("ARGUMENT_DEFINITION");
        enumValues016.setDescription("Indicates the directive is valid on a field argument SDL definition.");
        enumValues016.setIsDeprecated(false);
        EnumValue enumValues017 = new EnumValue();
        enumValues017.setName("INTERFACE");
        enumValues017.setDescription("Indicates the directive is valid on an interface SDL definition.");
        enumValues017.setIsDeprecated(false);
        EnumValue enumValues018 = new EnumValue();
        enumValues018.setName("UNION");
        enumValues018.setDescription("Indicates the directive is valid on an union SDL definition.");
        enumValues018.setIsDeprecated(false);
        EnumValue enumValues019 = new EnumValue();
        enumValues019.setName("ENUM");
        enumValues019.setDescription("Indicates the directive is valid on an enum SDL definition.");
        enumValues019.setIsDeprecated(false);
        EnumValue enumValues020 = new EnumValue();
        enumValues020.setName("ENUM_VALUE");
        enumValues020.setDescription("Indicates the directive is valid on an enum value SDL definition.");
        enumValues020.setIsDeprecated(false);
        EnumValue enumValues021 = new EnumValue();
        enumValues021.setName("INPUT_OBJECT");
        enumValues021.setDescription("Indicates the directive is valid on an input object SDL definition.");
        enumValues021.setIsDeprecated(false);
        EnumValue enumValues022 = new EnumValue();
        enumValues022.setName("INPUT_FIELD_DEFINITION");
        enumValues022.setDescription("Indicates the directive is valid on an input object field SDL definition.");
        enumValues022.setIsDeprecated(false);
        Type types017 = new Type();
        types017.setKind(Kind.ENUM);
        types017.setName("__DirectiveLocation");
        types017.setDescription("An enum describing valid locations where a directive can be placed");
        types017.setEnumValues(Arrays.asList( //
                enumValues004, //
                enumValues005, //
                enumValues006, //
                enumValues007, //
                enumValues008, //
                enumValues009, //
                enumValues010, //
                enumValues011, //
                enumValues012, //
                enumValues013, //
                enumValues014, //
                enumValues015, //
                enumValues016, //
                enumValues017, //
                enumValues018, //
                enumValues019, //
                enumValues020, //
                enumValues021, //
                enumValues022));
        TypeRef ofType015 = new TypeRef();
        ofType015.setKind(Kind.SCALAR);
        ofType015.setName("String");
        TypeRef type031 = new TypeRef();
        type031.setKind(Kind.NON_NULL);
        type031.setOfType(ofType015);
        Field fields022 = new Field();
        fields022.setName("name");
        fields022.setArgs(Arrays.asList());
        fields022.setType(type031);
        fields022.setIsDeprecated(false);
        TypeRef type032 = new TypeRef();
        type032.setKind(Kind.SCALAR);
        type032.setName("String");
        Field fields023 = new Field();
        fields023.setName("description");
        fields023.setArgs(Arrays.asList());
        fields023.setType(type032);
        fields023.setIsDeprecated(false);
        TypeRef ofType016 = new TypeRef();
        ofType016.setKind(Kind.SCALAR);
        ofType016.setName("Boolean");
        TypeRef type033 = new TypeRef();
        type033.setKind(Kind.NON_NULL);
        type033.setOfType(ofType016);
        Field fields024 = new Field();
        fields024.setName("isDeprecated");
        fields024.setArgs(Arrays.asList());
        fields024.setType(type033);
        fields024.setIsDeprecated(false);
        TypeRef type034 = new TypeRef();
        type034.setKind(Kind.SCALAR);
        type034.setName("String");
        Field fields025 = new Field();
        fields025.setName("deprecationReason");
        fields025.setArgs(Arrays.asList());
        fields025.setType(type034);
        fields025.setIsDeprecated(false);
        Type types018 = new Type();
        types018.setKind(Kind.OBJECT);
        types018.setName("__EnumValue");
        types018.setFields(Arrays.asList( //
                fields022, //
                fields023, //
                fields024, //
                fields025));
        types018.setInterfaces(Arrays.asList());
        TypeRef ofType017 = new TypeRef();
        ofType017.setKind(Kind.SCALAR);
        ofType017.setName("String");
        TypeRef type035 = new TypeRef();
        type035.setKind(Kind.NON_NULL);
        type035.setOfType(ofType017);
        Field fields026 = new Field();
        fields026.setName("name");
        fields026.setArgs(Arrays.asList());
        fields026.setType(type035);
        fields026.setIsDeprecated(false);
        TypeRef type036 = new TypeRef();
        type036.setKind(Kind.SCALAR);
        type036.setName("String");
        Field fields027 = new Field();
        fields027.setName("description");
        fields027.setArgs(Arrays.asList());
        fields027.setType(type036);
        fields027.setIsDeprecated(false);
        TypeRef type037 = new TypeRef();
        type037.setKind(Kind.SCALAR);
        type037.setName("Boolean");
        InputValue args005 = new InputValue();
        args005.setName("includeDeprecated");
        args005.setIsDeprecated(false);
        args005.setType(type037);
        args005.setDefaultValue("false");
        TypeRef ofType020 = new TypeRef();
        ofType020.setKind(Kind.OBJECT);
        ofType020.setName("__InputValue");
        TypeRef ofType019 = new TypeRef();
        ofType019.setKind(Kind.NON_NULL);
        ofType019.setOfType(ofType020);
        TypeRef ofType018 = new TypeRef();
        ofType018.setKind(Kind.LIST);
        ofType018.setOfType(ofType019);
        TypeRef type038 = new TypeRef();
        type038.setKind(Kind.NON_NULL);
        type038.setOfType(ofType018);
        Field fields028 = new Field();
        fields028.setName("args");
        fields028.setArgs(Arrays.asList( //
                args005));
        fields028.setType(type038);
        fields028.setIsDeprecated(false);
        TypeRef ofType021 = new TypeRef();
        ofType021.setKind(Kind.OBJECT);
        ofType021.setName("__Type");
        TypeRef type039 = new TypeRef();
        type039.setKind(Kind.NON_NULL);
        type039.setOfType(ofType021);
        Field fields029 = new Field();
        fields029.setName("type");
        fields029.setArgs(Arrays.asList());
        fields029.setType(type039);
        fields029.setIsDeprecated(false);
        TypeRef ofType022 = new TypeRef();
        ofType022.setKind(Kind.SCALAR);
        ofType022.setName("Boolean");
        TypeRef type040 = new TypeRef();
        type040.setKind(Kind.NON_NULL);
        type040.setOfType(ofType022);
        Field fields030 = new Field();
        fields030.setName("isDeprecated");
        fields030.setArgs(Arrays.asList());
        fields030.setType(type040);
        fields030.setIsDeprecated(false);
        TypeRef type041 = new TypeRef();
        type041.setKind(Kind.SCALAR);
        type041.setName("String");
        Field fields031 = new Field();
        fields031.setName("deprecationReason");
        fields031.setArgs(Arrays.asList());
        fields031.setType(type041);
        fields031.setIsDeprecated(false);
        Type types019 = new Type();
        types019.setKind(Kind.OBJECT);
        types019.setName("__Field");
        types019.setFields(Arrays.asList( //
                fields026, //
                fields027, //
                fields028, //
                fields029, //
                fields030, //
                fields031));
        types019.setInterfaces(Arrays.asList());
        TypeRef ofType023 = new TypeRef();
        ofType023.setKind(Kind.SCALAR);
        ofType023.setName("String");
        TypeRef type042 = new TypeRef();
        type042.setKind(Kind.NON_NULL);
        type042.setOfType(ofType023);
        Field fields032 = new Field();
        fields032.setName("name");
        fields032.setArgs(Arrays.asList());
        fields032.setType(type042);
        fields032.setIsDeprecated(false);
        TypeRef type043 = new TypeRef();
        type043.setKind(Kind.SCALAR);
        type043.setName("String");
        Field fields033 = new Field();
        fields033.setName("description");
        fields033.setArgs(Arrays.asList());
        fields033.setType(type043);
        fields033.setIsDeprecated(false);
        TypeRef ofType024 = new TypeRef();
        ofType024.setKind(Kind.OBJECT);
        ofType024.setName("__Type");
        TypeRef type044 = new TypeRef();
        type044.setKind(Kind.NON_NULL);
        type044.setOfType(ofType024);
        Field fields034 = new Field();
        fields034.setName("type");
        fields034.setArgs(Arrays.asList());
        fields034.setType(type044);
        fields034.setIsDeprecated(false);
        TypeRef type045 = new TypeRef();
        type045.setKind(Kind.SCALAR);
        type045.setName("String");
        Field fields035 = new Field();
        fields035.setName("defaultValue");
        fields035.setArgs(Arrays.asList());
        fields035.setType(type045);
        fields035.setIsDeprecated(false);
        TypeRef type046 = new TypeRef();
        type046.setKind(Kind.SCALAR);
        type046.setName("Boolean");
        Field fields036 = new Field();
        fields036.setName("isDeprecated");
        fields036.setArgs(Arrays.asList());
        fields036.setType(type046);
        fields036.setIsDeprecated(false);
        TypeRef type047 = new TypeRef();
        type047.setKind(Kind.SCALAR);
        type047.setName("String");
        Field fields037 = new Field();
        fields037.setName("deprecationReason");
        fields037.setArgs(Arrays.asList());
        fields037.setType(type047);
        fields037.setIsDeprecated(false);
        Type types020 = new Type();
        types020.setKind(Kind.OBJECT);
        types020.setName("__InputValue");
        types020.setFields(Arrays.asList( //
                fields032, //
                fields033, //
                fields034, //
                fields035, //
                fields036, //
                fields037));
        types020.setInterfaces(Arrays.asList());
        TypeRef type048 = new TypeRef();
        type048.setKind(Kind.SCALAR);
        type048.setName("String");
        Field fields038 = new Field();
        fields038.setName("description");
        fields038.setArgs(Arrays.asList());
        fields038.setType(type048);
        fields038.setIsDeprecated(false);
        TypeRef ofType027 = new TypeRef();
        ofType027.setKind(Kind.OBJECT);
        ofType027.setName("__Type");
        TypeRef ofType026 = new TypeRef();
        ofType026.setKind(Kind.NON_NULL);
        ofType026.setOfType(ofType027);
        TypeRef ofType025 = new TypeRef();
        ofType025.setKind(Kind.LIST);
        ofType025.setOfType(ofType026);
        TypeRef type049 = new TypeRef();
        type049.setKind(Kind.NON_NULL);
        type049.setOfType(ofType025);
        Field fields039 = new Field();
        fields039.setName("types");
        fields039.setDescription("A list of all types supported by this server.");
        fields039.setArgs(Arrays.asList());
        fields039.setType(type049);
        fields039.setIsDeprecated(false);
        TypeRef ofType028 = new TypeRef();
        ofType028.setKind(Kind.OBJECT);
        ofType028.setName("__Type");
        TypeRef type050 = new TypeRef();
        type050.setKind(Kind.NON_NULL);
        type050.setOfType(ofType028);
        Field fields040 = new Field();
        fields040.setName("queryType");
        fields040.setDescription("The type that query operations will be rooted at.");
        fields040.setArgs(Arrays.asList());
        fields040.setType(type050);
        fields040.setIsDeprecated(false);
        TypeRef type051 = new TypeRef();
        type051.setKind(Kind.OBJECT);
        type051.setName("__Type");
        Field fields041 = new Field();
        fields041.setName("mutationType");
        fields041.setDescription("If this server supports mutation, the type that mutation operations will be rooted at.");
        fields041.setArgs(Arrays.asList());
        fields041.setType(type051);
        fields041.setIsDeprecated(false);
        TypeRef ofType031 = new TypeRef();
        ofType031.setKind(Kind.OBJECT);
        ofType031.setName("__Directive");
        TypeRef ofType030 = new TypeRef();
        ofType030.setKind(Kind.NON_NULL);
        ofType030.setOfType(ofType031);
        TypeRef ofType029 = new TypeRef();
        ofType029.setKind(Kind.LIST);
        ofType029.setOfType(ofType030);
        TypeRef type052 = new TypeRef();
        type052.setKind(Kind.NON_NULL);
        type052.setOfType(ofType029);
        Field fields042 = new Field();
        fields042.setName("directives");
        fields042.setDescription("'A list of all directives supported by this server.");
        fields042.setArgs(Arrays.asList());
        fields042.setType(type052);
        fields042.setIsDeprecated(false);
        TypeRef type053 = new TypeRef();
        type053.setKind(Kind.OBJECT);
        type053.setName("__Type");
        Field fields043 = new Field();
        fields043.setName("subscriptionType");
        fields043.setDescription("'If this server support subscription, the type that subscription operations will be rooted at.");
        fields043.setArgs(Arrays.asList());
        fields043.setType(type053);
        fields043.setIsDeprecated(false);
        Type types021 = new Type();
        types021.setKind(Kind.OBJECT);
        types021.setName("__Schema");
        types021.setDescription("A GraphQL Introspection defines the capabilities of a GraphQL server. It exposes all available types and directives on the server, the entry points for query, mutation, and subscription operations.");
        types021.setFields(Arrays.asList( //
                fields038, //
                fields039, //
                fields040, //
                fields041, //
                fields042, //
                fields043));
        types021.setInterfaces(Arrays.asList());
        TypeRef ofType032 = new TypeRef();
        ofType032.setKind(Kind.ENUM);
        ofType032.setName("__TypeKind");
        TypeRef type054 = new TypeRef();
        type054.setKind(Kind.NON_NULL);
        type054.setOfType(ofType032);
        Field fields044 = new Field();
        fields044.setName("kind");
        fields044.setArgs(Arrays.asList());
        fields044.setType(type054);
        fields044.setIsDeprecated(false);
        TypeRef type055 = new TypeRef();
        type055.setKind(Kind.SCALAR);
        type055.setName("String");
        Field fields045 = new Field();
        fields045.setName("name");
        fields045.setArgs(Arrays.asList());
        fields045.setType(type055);
        fields045.setIsDeprecated(false);
        TypeRef type056 = new TypeRef();
        type056.setKind(Kind.SCALAR);
        type056.setName("String");
        Field fields046 = new Field();
        fields046.setName("description");
        fields046.setArgs(Arrays.asList());
        fields046.setType(type056);
        fields046.setIsDeprecated(false);
        TypeRef type057 = new TypeRef();
        type057.setKind(Kind.SCALAR);
        type057.setName("Boolean");
        InputValue args006 = new InputValue();
        args006.setName("includeDeprecated");
        args006.setIsDeprecated(false);
        args006.setType(type057);
        args006.setDefaultValue("false");
        TypeRef ofType034 = new TypeRef();
        ofType034.setKind(Kind.OBJECT);
        ofType034.setName("__Field");
        TypeRef ofType033 = new TypeRef();
        ofType033.setKind(Kind.NON_NULL);
        ofType033.setOfType(ofType034);
        TypeRef type058 = new TypeRef();
        type058.setKind(Kind.LIST);
        type058.setOfType(ofType033);
        Field fields047 = new Field();
        fields047.setName("fields");
        fields047.setArgs(Arrays.asList( //
                args006));
        fields047.setType(type058);
        fields047.setIsDeprecated(false);
        TypeRef ofType036 = new TypeRef();
        ofType036.setKind(Kind.OBJECT);
        ofType036.setName("__Type");
        TypeRef ofType035 = new TypeRef();
        ofType035.setKind(Kind.NON_NULL);
        ofType035.setOfType(ofType036);
        TypeRef type059 = new TypeRef();
        type059.setKind(Kind.LIST);
        type059.setOfType(ofType035);
        Field fields048 = new Field();
        fields048.setName("interfaces");
        fields048.setArgs(Arrays.asList());
        fields048.setType(type059);
        fields048.setIsDeprecated(false);
        TypeRef ofType038 = new TypeRef();
        ofType038.setKind(Kind.OBJECT);
        ofType038.setName("__Type");
        TypeRef ofType037 = new TypeRef();
        ofType037.setKind(Kind.NON_NULL);
        ofType037.setOfType(ofType038);
        TypeRef type060 = new TypeRef();
        type060.setKind(Kind.LIST);
        type060.setOfType(ofType037);
        Field fields049 = new Field();
        fields049.setName("possibleTypes");
        fields049.setArgs(Arrays.asList());
        fields049.setType(type060);
        fields049.setIsDeprecated(false);
        TypeRef type061 = new TypeRef();
        type061.setKind(Kind.SCALAR);
        type061.setName("Boolean");
        InputValue args007 = new InputValue();
        args007.setName("includeDeprecated");
        args007.setIsDeprecated(false);
        args007.setType(type061);
        args007.setDefaultValue("false");
        TypeRef ofType040 = new TypeRef();
        ofType040.setKind(Kind.OBJECT);
        ofType040.setName("__EnumValue");
        TypeRef ofType039 = new TypeRef();
        ofType039.setKind(Kind.NON_NULL);
        ofType039.setOfType(ofType040);
        TypeRef type062 = new TypeRef();
        type062.setKind(Kind.LIST);
        type062.setOfType(ofType039);
        Field fields050 = new Field();
        fields050.setName("enumValues");
        fields050.setArgs(Arrays.asList( //
                args007));
        fields050.setType(type062);
        fields050.setIsDeprecated(false);
        TypeRef type063 = new TypeRef();
        type063.setKind(Kind.SCALAR);
        type063.setName("Boolean");
        InputValue args008 = new InputValue();
        args008.setName("includeDeprecated");
        args008.setIsDeprecated(false);
        args008.setType(type063);
        args008.setDefaultValue("false");
        TypeRef ofType042 = new TypeRef();
        ofType042.setKind(Kind.OBJECT);
        ofType042.setName("__InputValue");
        TypeRef ofType041 = new TypeRef();
        ofType041.setKind(Kind.NON_NULL);
        ofType041.setOfType(ofType042);
        TypeRef type064 = new TypeRef();
        type064.setKind(Kind.LIST);
        type064.setOfType(ofType041);
        Field fields051 = new Field();
        fields051.setName("inputFields");
        fields051.setArgs(Arrays.asList( //
                args008));
        fields051.setType(type064);
        fields051.setIsDeprecated(false);
        TypeRef type065 = new TypeRef();
        type065.setKind(Kind.OBJECT);
        type065.setName("__Type");
        Field fields052 = new Field();
        fields052.setName("ofType");
        fields052.setArgs(Arrays.asList());
        fields052.setType(type065);
        fields052.setIsDeprecated(false);
        TypeRef type066 = new TypeRef();
        type066.setKind(Kind.SCALAR);
        type066.setName("Boolean");
        Field fields053 = new Field();
        fields053.setName("isOneOf");
        fields053.setDescription("This field is considered experimental because it has not yet been ratified in the graphql specification");
        fields053.setArgs(Arrays.asList());
        fields053.setType(type066);
        fields053.setIsDeprecated(false);
        TypeRef type067 = new TypeRef();
        type067.setKind(Kind.SCALAR);
        type067.setName("String");
        Field fields054 = new Field();
        fields054.setName("specifiedByURL");
        fields054.setArgs(Arrays.asList());
        fields054.setType(type067);
        fields054.setIsDeprecated(false);
        TypeRef type068 = new TypeRef();
        type068.setKind(Kind.SCALAR);
        type068.setName("String");
        Field fields055 = new Field();
        fields055.setName("specifiedByUrl");
        fields055.setArgs(Arrays.asList());
        fields055.setType(type068);
        fields055.setIsDeprecated(true);
        fields055.setDeprecationReason("This legacy name has been replaced by `specifiedByURL`");
        Type types022 = new Type();
        types022.setKind(Kind.OBJECT);
        types022.setName("__Type");
        types022.setFields(Arrays.asList( //
                fields044, //
                fields045, //
                fields046, //
                fields047, //
                fields048, //
                fields049, //
                fields050, //
                fields051, //
                fields052, //
                fields053, //
                fields054, //
                fields055));
        types022.setInterfaces(Arrays.asList());
        EnumValue enumValues023 = new EnumValue();
        enumValues023.setName("SCALAR");
        enumValues023.setDescription("Indicates this type is a scalar. 'specifiedByURL' is a valid field");
        enumValues023.setIsDeprecated(false);
        EnumValue enumValues024 = new EnumValue();
        enumValues024.setName("OBJECT");
        enumValues024.setDescription("Indicates this type is an object. `fields` and `interfaces` are valid fields.");
        enumValues024.setIsDeprecated(false);
        EnumValue enumValues025 = new EnumValue();
        enumValues025.setName("INTERFACE");
        enumValues025.setDescription("Indicates this type is an interface. `fields` and `possibleTypes` are valid fields.");
        enumValues025.setIsDeprecated(false);
        EnumValue enumValues026 = new EnumValue();
        enumValues026.setName("UNION");
        enumValues026.setDescription("Indicates this type is a union. `possibleTypes` is a valid field.");
        enumValues026.setIsDeprecated(false);
        EnumValue enumValues027 = new EnumValue();
        enumValues027.setName("ENUM");
        enumValues027.setDescription("Indicates this type is an enum. `enumValues` is a valid field.");
        enumValues027.setIsDeprecated(false);
        EnumValue enumValues028 = new EnumValue();
        enumValues028.setName("INPUT_OBJECT");
        enumValues028.setDescription("Indicates this type is an input object. `inputFields` is a valid field.");
        enumValues028.setIsDeprecated(false);
        EnumValue enumValues029 = new EnumValue();
        enumValues029.setName("LIST");
        enumValues029.setDescription("Indicates this type is a list. `ofType` is a valid field.");
        enumValues029.setIsDeprecated(false);
        EnumValue enumValues030 = new EnumValue();
        enumValues030.setName("NON_NULL");
        enumValues030.setDescription("Indicates this type is a non-null. `ofType` is a valid field.");
        enumValues030.setIsDeprecated(false);
        Type types023 = new Type();
        types023.setKind(Kind.ENUM);
        types023.setName("__TypeKind");
        types023.setDescription("An enum describing what kind of type a given __Type is");
        types023.setEnumValues(Arrays.asList( //
                enumValues023, //
                enumValues024, //
                enumValues025, //
                enumValues026, //
                enumValues027, //
                enumValues028, //
                enumValues029, //
                enumValues030));
        TypeRef ofType043 = new TypeRef();
        ofType043.setKind(Kind.SCALAR);
        ofType043.setName("Boolean");
        TypeRef type069 = new TypeRef();
        type069.setKind(Kind.NON_NULL);
        type069.setOfType(ofType043);
        InputValue args009 = new InputValue();
        args009.setName("if");
        args009.setDescription("Included when true.");
        args009.setIsDeprecated(false);
        args009.setType(type069);
        Directive directives001 = new Directive();
        directives001.setName("include");
        directives001.setDescription("Directs the executor to include this field or fragment only when the `if` argument is true");
        directives001.setIsRepeatable(false);
        directives001.setLocations(Arrays.asList("FIELD", "FRAGMENT_SPREAD", "INLINE_FRAGMENT"));
        directives001.setArgs(Arrays.asList( //
                args009));
        TypeRef ofType044 = new TypeRef();
        ofType044.setKind(Kind.SCALAR);
        ofType044.setName("Boolean");
        TypeRef type070 = new TypeRef();
        type070.setKind(Kind.NON_NULL);
        type070.setOfType(ofType044);
        InputValue args010 = new InputValue();
        args010.setName("if");
        args010.setDescription("Skipped when true.");
        args010.setIsDeprecated(false);
        args010.setType(type070);
        Directive directives002 = new Directive();
        directives002.setName("skip");
        directives002.setDescription("Directs the executor to skip this field or fragment when the `if` argument is true.");
        directives002.setIsRepeatable(false);
        directives002.setLocations(Arrays.asList("FIELD", "FRAGMENT_SPREAD", "INLINE_FRAGMENT"));
        directives002.setArgs(Arrays.asList( //
                args010));
        TypeRef type071 = new TypeRef();
        type071.setKind(Kind.SCALAR);
        type071.setName("String");
        InputValue args011 = new InputValue();
        args011.setName("reason");
        args011.setIsDeprecated(false);
        args011.setType(type071);
        Directive directives003 = new Directive();
        directives003.setName("deprecated");
        directives003.setDescription("Marks the field, argument, input field or enum value as deprecated");
        directives003.setIsRepeatable(false);
        directives003.setLocations(Arrays.asList("FIELD_DEFINITION", "ARGUMENT_DEFINITION", "ENUM_VALUE", "INPUT_FIELD_DEFINITION"));
        directives003.setArgs(Arrays.asList( //
                args011));
        TypeRef type072 = new TypeRef();
        type072.setKind(Kind.SCALAR);
        type072.setName("BigInteger");
        InputValue args012 = new InputValue();
        args012.setName("min");
        args012.setIsDeprecated(false);
        args012.setType(type072);
        TypeRef type073 = new TypeRef();
        type073.setKind(Kind.SCALAR);
        type073.setName("BigInteger");
        InputValue args013 = new InputValue();
        args013.setName("max");
        args013.setIsDeprecated(false);
        args013.setType(type073);
        TypeRef type074 = new TypeRef();
        type074.setKind(Kind.SCALAR);
        type074.setName("Int");
        InputValue args014 = new InputValue();
        args014.setName("minLength");
        args014.setIsDeprecated(false);
        args014.setType(type074);
        TypeRef type075 = new TypeRef();
        type075.setKind(Kind.SCALAR);
        type075.setName("BigDecimal");
        InputValue args015 = new InputValue();
        args015.setName("maxFloat");
        args015.setIsDeprecated(false);
        args015.setType(type075);
        TypeRef type076 = new TypeRef();
        type076.setKind(Kind.SCALAR);
        type076.setName("String");
        InputValue args016 = new InputValue();
        args016.setName("format");
        args016.setIsDeprecated(false);
        args016.setType(type076);
        TypeRef type077 = new TypeRef();
        type077.setKind(Kind.SCALAR);
        type077.setName("String");
        InputValue args017 = new InputValue();
        args017.setName("pattern");
        args017.setIsDeprecated(false);
        args017.setType(type077);
        TypeRef type078 = new TypeRef();
        type078.setKind(Kind.SCALAR);
        type078.setName("BigDecimal");
        InputValue args018 = new InputValue();
        args018.setName("minFloat");
        args018.setIsDeprecated(false);
        args018.setType(type078);
        TypeRef type079 = new TypeRef();
        type079.setKind(Kind.SCALAR);
        type079.setName("Int");
        InputValue args019 = new InputValue();
        args019.setName("maxLength");
        args019.setIsDeprecated(false);
        args019.setType(type079);
        Directive directives004 = new Directive();
        directives004.setName("constraint");
        directives004.setDescription("Indicates a Bean Validation constraint");
        directives004.setIsRepeatable(true);
        directives004.setLocations(Arrays.asList("ARGUMENT_DEFINITION", "INPUT_FIELD_DEFINITION"));
        directives004.setArgs(Arrays.asList( //
                args012, //
                args013, //
                args014, //
                args015, //
                args016, //
                args017, //
                args018, //
                args019));
        TypeRef type080 = new TypeRef();
        type080.setKind(Kind.SCALAR);
        type080.setName("String");
        InputValue args020 = new InputValue();
        args020.setName("value");
        args020.setIsDeprecated(false);
        args020.setType(type080);
        Directive directives005 = new Directive();
        directives005.setName("rolesAllowed");
        directives005.setDescription("Used to specify the role required to execute a given field or operation.");
        directives005.setIsRepeatable(false);
        directives005.setLocations(Arrays.asList("FIELD_DEFINITION"));
        directives005.setArgs(Arrays.asList( //
                args020));
        Directive directives006 = new Directive();
        directives006.setName("oneOf");
        directives006.setDescription("Indicates an Input Object is a OneOf Input Object.");
        directives006.setIsRepeatable(false);
        directives006.setLocations(Arrays.asList("INPUT_OBJECT"));
        directives006.setArgs(Arrays.asList());
        TypeRef ofType045 = new TypeRef();
        ofType045.setKind(Kind.SCALAR);
        ofType045.setName("String");
        TypeRef type081 = new TypeRef();
        type081.setKind(Kind.NON_NULL);
        type081.setOfType(ofType045);
        InputValue args021 = new InputValue();
        args021.setName("url");
        args021.setDescription("The URL that specifies the behaviour of this scalar.");
        args021.setIsDeprecated(false);
        args021.setType(type081);
        Directive directives007 = new Directive();
        directives007.setName("specifiedBy");
        directives007.setDescription("Exposes a URL that specifies the behaviour of this scalar.");
        directives007.setIsRepeatable(false);
        directives007.setLocations(Arrays.asList("SCALAR"));
        directives007.setArgs(Arrays.asList( //
                args021));
        Schema schema = new Schema();
        schema.setQueryType(queryType001);
        schema.setMutationType(mutationType001);
        schema.setTypes(Arrays.asList( //
                types001, //
                types002, //
                types003, //
                types004, //
                types005, //
                types006, //
                types007, //
                types008, //
                types009, //
                types010, //
                types011, //
                types012, //
                types013, //
                types014, //
                types015, //
                types016, //
                types017, //
                types018, //
                types019, //
                types020, //
                types021, //
                types022, //
                types023));
        schema.setDirectives(Arrays.asList( //
                directives001, //
                directives002, //
                directives003, //
                directives004, //
                directives005, //
                directives006, //
                directives007));
        return schema;
    }
}
