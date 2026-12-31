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

public class SuperheroesSplittedSchemaData {

    public static Schema create() {
        QueryType queryType001 = create$QueryType$Query();
        MutationType mutationType001 = create$MutationType$Mutation();
        Type types001 = create$Ability();
        Type types002 = create$Attribute();
        Type types003 = create$BigDecimal();
        Type types004 = create$BigInteger();
        Type types005 = create$Boolean();
        Type types006 = create$City();
        Type types007 = create$CityInput();
        Type types008 = create$Gender();
        Type types009 = create$Int();
        Type types010 = create$Mutation();
        Type types011 = create$Query();
        Type types012 = create$String();
        Type types013 = create$Superhero();
        Type types014 = create$SuperheroInput();
        Type types015 = create$Superpower();
        Type types016 = create$__Directive();
        Type types017 = create$__DirectiveLocation();
        Type types018 = create$__EnumValue();
        Type types019 = create$__Field();
        Type types020 = create$__InputValue();
        Type types021 = create$__Schema();
        Type types022 = create$__Type();
        Type types023 = create$__TypeKind();
        Directive directives001 = create$include();
        Directive directives002 = create$skip();
        Directive directives003 = create$deprecated();
        Directive directives004 = create$constraint();
        Directive directives005 = create$rolesAllowed();
        Directive directives006 = create$oneOf();
        Directive directives007 = create$specifiedBy();
        Schema item = new Schema();
        item.setQueryType(queryType001);
        item.setMutationType(mutationType001);
        item.setTypes(Arrays.asList( //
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
        item.setDirectives(Arrays.asList( //
                directives001, //
                directives002, //
                directives003, //
                directives004, //
                directives005, //
                directives006, //
                directives007));
        return item;
    }

    public static QueryType create$QueryType$Query() {
        QueryType item = new QueryType();
        item.setName("Query");
        return item;
    }

    public static MutationType create$MutationType$Mutation() {
        MutationType item = new MutationType();
        item.setName("Mutation");
        return item;
    }

    public static Type create$Ability() {
        TypeRef possibleTypes001 = create$Ability$Attribute();
        TypeRef possibleTypes002 = create$Ability$Superpower();
        Type item = new Type();
        item.setKind(Kind.UNION);
        item.setName("Ability");
        item.setDescription("An ability that a superhero possesses, which can be either a superpower or a general attribute");
        item.setPossibleTypes(Arrays.asList( //
                possibleTypes001, //
                possibleTypes002));
        return item;
    }

    public static TypeRef create$Ability$Attribute() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("Attribute");
        return item;
    }

    public static TypeRef create$Ability$Superpower() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("Superpower");
        return item;
    }

    public static Type create$Attribute() {
        Field fields001 = create$Attribute$motivation();
        Field fields002 = create$Attribute$name();
        Field fields003 = create$Attribute$rating();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("Attribute");
        item.setDescription("A general attribute that a superhero possesses");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$Attribute$motivation() {
        TypeRef type001 = create$Attribute$motivation$String();
        Field item = new Field();
        item.setName("motivation");
        item.setDescription("Explanation why the rating is given");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Attribute$motivation$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$Attribute$name() {
        TypeRef type001 = create$Attribute$name$String();
        Field item = new Field();
        item.setName("name");
        item.setDescription("Attribute name (e.g. intelligence, strength, speed ...) that describes a superhero");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Attribute$name$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$Attribute$rating() {
        TypeRef type001 = create$Attribute$rating$Int();
        Field item = new Field();
        item.setName("rating");
        item.setDescription("Value from 0-100 indicating their rating for that particular attribute");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Attribute$rating$Int() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Int");
        return item;
    }

    public static Type create$BigDecimal() {
        Type item = new Type();
        item.setKind(Kind.SCALAR);
        item.setName("BigDecimal");
        item.setDescription("Scalar for BigDecimal");
        return item;
    }

    public static Type create$BigInteger() {
        Type item = new Type();
        item.setKind(Kind.SCALAR);
        item.setName("BigInteger");
        item.setDescription("Scalar for BigInteger");
        return item;
    }

    public static Type create$Boolean() {
        Type item = new Type();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        item.setDescription("Built-in Boolean");
        return item;
    }

    public static Type create$City() {
        Field fields001 = create$City$name();
        Field fields002 = create$City$symbol();
        Field fields003 = create$City$superheroes();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("City");
        item.setDescription("City where a superhero is located or operates");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$City$name() {
        TypeRef type001 = create$City$name$String();
        Field item = new Field();
        item.setName("name");
        item.setDescription("The name of the city");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$City$name$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$City$symbol() {
        TypeRef type001 = create$City$symbol$String();
        Field item = new Field();
        item.setName("symbol");
        item.setDescription("A short abbreviation or symbolic representation of the city");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$City$symbol$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$City$superheroes() {
        TypeRef type001 = create$City$superheroes$LIST();
        Field item = new Field();
        item.setName("superheroes");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$City$superheroes$LIST() {
        TypeRef ofType001 = create$City$superheroes$LIST$Superhero();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$City$superheroes$LIST$Superhero() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("Superhero");
        return item;
    }

    public static Type create$CityInput() {
        InputValue inputFields001 = create$CityInput$name();
        InputValue inputFields002 = create$CityInput$symbol();
        Type item = new Type();
        item.setKind(Kind.INPUT_OBJECT);
        item.setName("CityInput");
        item.setDescription("City where a superhero is located or operates");
        item.setInputFields(Arrays.asList( //
                inputFields001, //
                inputFields002));
        return item;
    }

    public static InputValue create$CityInput$name() {
        TypeRef type001 = create$CityInput$name$String();
        InputValue item = new InputValue();
        item.setName("name");
        item.setDescription("The name of the city");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$CityInput$name$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static InputValue create$CityInput$symbol() {
        TypeRef type001 = create$CityInput$symbol$String();
        InputValue item = new InputValue();
        item.setName("symbol");
        item.setDescription("A short abbreviation or symbolic representation of the city");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$CityInput$symbol$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$Gender() {
        EnumValue enumValues001 = create$Gender$FEMALE();
        EnumValue enumValues002 = create$Gender$MALE();
        EnumValue enumValues003 = create$Gender$NOT_APPLICABLE();
        Type item = new Type();
        item.setKind(Kind.ENUM);
        item.setName("Gender");
        item.setDescription("Gender of a superhero");
        item.setEnumValues(Arrays.asList( //
                enumValues001, //
                enumValues002, //
                enumValues003));
        return item;
    }

    public static EnumValue create$Gender$FEMALE() {
        EnumValue item = new EnumValue();
        item.setName("FEMALE");
        item.setDescription("Female");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$Gender$MALE() {
        EnumValue item = new EnumValue();
        item.setName("MALE");
        item.setDescription("Male");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$Gender$NOT_APPLICABLE() {
        EnumValue item = new EnumValue();
        item.setName("NOT_APPLICABLE");
        item.setDescription("Not applicable or unknown");
        item.setIsDeprecated(false);
        return item;
    }

    public static Type create$Int() {
        Type item = new Type();
        item.setKind(Kind.SCALAR);
        item.setName("Int");
        item.setDescription("Scalar for Int");
        return item;
    }

    public static Type create$Mutation() {
        Field fields001 = create$Mutation$createSuperhero();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("Mutation");
        item.setDescription("Mutation root");
        item.setFields(Arrays.asList( //
                fields001));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$Mutation$createSuperhero() {
        InputValue args001 = create$Mutation$createSuperhero$superhero();
        TypeRef type001 = create$Mutation$createSuperhero$Superhero();
        Field item = new Field();
        item.setName("createSuperhero");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$Mutation$createSuperhero$superhero() {
        TypeRef type001 = create$Mutation$createSuperhero$superhero$SuperheroInput();
        InputValue item = new InputValue();
        item.setName("superhero");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$Mutation$createSuperhero$superhero$SuperheroInput() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.INPUT_OBJECT);
        item.setName("SuperheroInput");
        return item;
    }

    public static TypeRef create$Mutation$createSuperhero$Superhero() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("Superhero");
        return item;
    }

    public static Type create$Query() {
        Field fields001 = create$Query$city();
        Field fields002 = create$Query$allCities();
        Field fields003 = create$Query$superhero();
        Field fields004 = create$Query$allSuperheroes();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("Query");
        item.setDescription("Query root");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$Query$city() {
        InputValue args001 = create$Query$city$cityId();
        TypeRef type001 = create$Query$city$City();
        Field item = new Field();
        item.setName("city");
        item.setDescription("Get a City.");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$Query$city$cityId() {
        TypeRef type001 = create$Query$city$cityId$NON_NULL();
        InputValue item = new InputValue();
        item.setName("cityId");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$Query$city$cityId$NON_NULL() {
        TypeRef ofType001 = create$Query$city$cityId$NON_NULL$Int();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$Query$city$cityId$NON_NULL$Int() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Int");
        return item;
    }

    public static TypeRef create$Query$city$City() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("City");
        return item;
    }

    public static Field create$Query$allCities() {
        TypeRef type001 = create$Query$allCities$LIST();
        Field item = new Field();
        item.setName("allCities");
        item.setDescription("Get all cities.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Query$allCities$LIST() {
        TypeRef ofType001 = create$Query$allCities$LIST$City();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$Query$allCities$LIST$City() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("City");
        return item;
    }

    public static Field create$Query$superhero() {
        InputValue args001 = create$Query$superhero$heroId();
        TypeRef type001 = create$Query$superhero$Superhero();
        Field item = new Field();
        item.setName("superhero");
        item.setDescription("Get a super hero.");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$Query$superhero$heroId() {
        TypeRef type001 = create$Query$superhero$heroId$NON_NULL();
        InputValue item = new InputValue();
        item.setName("heroId");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$Query$superhero$heroId$NON_NULL() {
        TypeRef ofType001 = create$Query$superhero$heroId$NON_NULL$Int();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$Query$superhero$heroId$NON_NULL$Int() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Int");
        return item;
    }

    public static TypeRef create$Query$superhero$Superhero() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("Superhero");
        return item;
    }

    public static Field create$Query$allSuperheroes() {
        TypeRef type001 = create$Query$allSuperheroes$LIST();
        Field item = new Field();
        item.setName("allSuperheroes");
        item.setDescription("Get all superheroes.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Query$allSuperheroes$LIST() {
        TypeRef ofType001 = create$Query$allSuperheroes$LIST$Superhero();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$Query$allSuperheroes$LIST$Superhero() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("Superhero");
        return item;
    }

    public static Type create$String() {
        Type item = new Type();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        item.setDescription("Built-in String");
        return item;
    }

    public static Type create$Superhero() {
        Field fields001 = create$Superhero$abilities();
        Field fields002 = create$Superhero$city();
        Field fields003 = create$Superhero$gender();
        Field fields004 = create$Superhero$name();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("Superhero");
        item.setDescription("Representation of a Superhero");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$Superhero$abilities() {
        TypeRef type001 = create$Superhero$abilities$LIST();
        Field item = new Field();
        item.setName("abilities");
        item.setDescription("A list of abilities the superhero possesses, which can be superpowers or general attributes");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Superhero$abilities$LIST() {
        TypeRef ofType001 = create$Superhero$abilities$LIST$Ability();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$Superhero$abilities$LIST$Ability() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.UNION);
        item.setName("Ability");
        return item;
    }

    public static Field create$Superhero$city() {
        TypeRef type001 = create$Superhero$city$City();
        Field item = new Field();
        item.setName("city");
        item.setDescription("The city where the superhero is based or operates");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Superhero$city$City() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("City");
        return item;
    }

    public static Field create$Superhero$gender() {
        TypeRef type001 = create$Superhero$gender$Gender();
        Field item = new Field();
        item.setName("gender");
        item.setDescription("The gender of the superhero");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Superhero$gender$Gender() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.ENUM);
        item.setName("Gender");
        return item;
    }

    public static Field create$Superhero$name() {
        TypeRef type001 = create$Superhero$name$String();
        Field item = new Field();
        item.setName("name");
        item.setDescription("The name of the superhero");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Superhero$name$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$SuperheroInput() {
        InputValue inputFields001 = create$SuperheroInput$city();
        InputValue inputFields002 = create$SuperheroInput$gender();
        InputValue inputFields003 = create$SuperheroInput$name();
        Type item = new Type();
        item.setKind(Kind.INPUT_OBJECT);
        item.setName("SuperheroInput");
        item.setDescription("Representation of a Superhero");
        item.setInputFields(Arrays.asList( //
                inputFields001, //
                inputFields002, //
                inputFields003));
        return item;
    }

    public static InputValue create$SuperheroInput$city() {
        TypeRef type001 = create$SuperheroInput$city$CityInput();
        InputValue item = new InputValue();
        item.setName("city");
        item.setDescription("The city where the superhero is based or operates");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$SuperheroInput$city$CityInput() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.INPUT_OBJECT);
        item.setName("CityInput");
        return item;
    }

    public static InputValue create$SuperheroInput$gender() {
        TypeRef type001 = create$SuperheroInput$gender$Gender();
        InputValue item = new InputValue();
        item.setName("gender");
        item.setDescription("The gender of the superhero");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$SuperheroInput$gender$Gender() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.ENUM);
        item.setName("Gender");
        return item;
    }

    public static InputValue create$SuperheroInput$name() {
        TypeRef type001 = create$SuperheroInput$name$String();
        InputValue item = new InputValue();
        item.setName("name");
        item.setDescription("The name of the superhero");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$SuperheroInput$name$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$Superpower() {
        Field fields001 = create$Superpower$name();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("Superpower");
        item.setDescription("A superpower that a superhero possesses");
        item.setFields(Arrays.asList( //
                fields001));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$Superpower$name() {
        TypeRef type001 = create$Superpower$name$String();
        Field item = new Field();
        item.setName("name");
        item.setDescription("The name of the superpower that a superherow has");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$Superpower$name$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$__Directive() {
        Field fields001 = create$__Directive$name();
        Field fields002 = create$__Directive$description();
        Field fields003 = create$__Directive$isRepeatable();
        Field fields004 = create$__Directive$locations();
        Field fields005 = create$__Directive$args();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("__Directive");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004, //
                fields005));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$__Directive$name() {
        TypeRef type001 = create$__Directive$name$NON_NULL();
        Field item = new Field();
        item.setName("name");
        item.setDescription("The __Directive type represents a Directive that a server supports.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Directive$name$NON_NULL() {
        TypeRef ofType001 = create$__Directive$name$NON_NULL$String();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$name$NON_NULL$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Directive$description() {
        TypeRef type001 = create$__Directive$description$String();
        Field item = new Field();
        item.setName("description");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Directive$description$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Directive$isRepeatable() {
        TypeRef type001 = create$__Directive$isRepeatable$NON_NULL();
        Field item = new Field();
        item.setName("isRepeatable");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Directive$isRepeatable$NON_NULL() {
        TypeRef ofType001 = create$__Directive$isRepeatable$NON_NULL$Boolean();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$isRepeatable$NON_NULL$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static Field create$__Directive$locations() {
        TypeRef type001 = create$__Directive$locations$NON_NULL();
        Field item = new Field();
        item.setName("locations");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Directive$locations$NON_NULL() {
        TypeRef ofType001 = create$__Directive$locations$NON_NULL$LIST();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$locations$NON_NULL$LIST() {
        TypeRef ofType001 = create$__Directive$locations$NON_NULL$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$locations$NON_NULL$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Directive$locations$NON_NULL$LIST$NON_NULL$__DirectiveLocation();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$locations$NON_NULL$LIST$NON_NULL$__DirectiveLocation() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.ENUM);
        item.setName("__DirectiveLocation");
        return item;
    }

    public static Field create$__Directive$args() {
        InputValue args001 = create$__Directive$args$includeDeprecated();
        TypeRef type001 = create$__Directive$args$NON_NULL();
        Field item = new Field();
        item.setName("args");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$__Directive$args$includeDeprecated() {
        TypeRef type001 = create$__Directive$args$includeDeprecated$Boolean();
        InputValue item = new InputValue();
        item.setName("includeDeprecated");
        item.setIsDeprecated(false);
        item.setType(type001);
        item.setDefaultValue("false");
        return item;
    }

    public static TypeRef create$__Directive$args$includeDeprecated$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static TypeRef create$__Directive$args$NON_NULL() {
        TypeRef ofType001 = create$__Directive$args$NON_NULL$LIST();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$args$NON_NULL$LIST() {
        TypeRef ofType001 = create$__Directive$args$NON_NULL$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$args$NON_NULL$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Directive$args$NON_NULL$LIST$NON_NULL$__InputValue();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Directive$args$NON_NULL$LIST$NON_NULL$__InputValue() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__InputValue");
        return item;
    }

    public static Type create$__DirectiveLocation() {
        EnumValue enumValues001 = create$__DirectiveLocation$QUERY();
        EnumValue enumValues002 = create$__DirectiveLocation$MUTATION();
        EnumValue enumValues003 = create$__DirectiveLocation$SUBSCRIPTION();
        EnumValue enumValues004 = create$__DirectiveLocation$FIELD();
        EnumValue enumValues005 = create$__DirectiveLocation$FRAGMENT_DEFINITION();
        EnumValue enumValues006 = create$__DirectiveLocation$FRAGMENT_SPREAD();
        EnumValue enumValues007 = create$__DirectiveLocation$INLINE_FRAGMENT();
        EnumValue enumValues008 = create$__DirectiveLocation$VARIABLE_DEFINITION();
        EnumValue enumValues009 = create$__DirectiveLocation$SCHEMA();
        EnumValue enumValues010 = create$__DirectiveLocation$SCALAR();
        EnumValue enumValues011 = create$__DirectiveLocation$OBJECT();
        EnumValue enumValues012 = create$__DirectiveLocation$FIELD_DEFINITION();
        EnumValue enumValues013 = create$__DirectiveLocation$ARGUMENT_DEFINITION();
        EnumValue enumValues014 = create$__DirectiveLocation$INTERFACE();
        EnumValue enumValues015 = create$__DirectiveLocation$UNION();
        EnumValue enumValues016 = create$__DirectiveLocation$ENUM();
        EnumValue enumValues017 = create$__DirectiveLocation$ENUM_VALUE();
        EnumValue enumValues018 = create$__DirectiveLocation$INPUT_OBJECT();
        EnumValue enumValues019 = create$__DirectiveLocation$INPUT_FIELD_DEFINITION();
        Type item = new Type();
        item.setKind(Kind.ENUM);
        item.setName("__DirectiveLocation");
        item.setDescription("An enum describing valid locations where a directive can be placed");
        item.setEnumValues(Arrays.asList( //
                enumValues001, //
                enumValues002, //
                enumValues003, //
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
                enumValues019));
        return item;
    }

    public static EnumValue create$__DirectiveLocation$QUERY() {
        EnumValue item = new EnumValue();
        item.setName("QUERY");
        item.setDescription("Indicates the directive is valid on queries.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$MUTATION() {
        EnumValue item = new EnumValue();
        item.setName("MUTATION");
        item.setDescription("Indicates the directive is valid on mutations.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$SUBSCRIPTION() {
        EnumValue item = new EnumValue();
        item.setName("SUBSCRIPTION");
        item.setDescription("Indicates the directive is valid on subscriptions.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$FIELD() {
        EnumValue item = new EnumValue();
        item.setName("FIELD");
        item.setDescription("Indicates the directive is valid on fields.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$FRAGMENT_DEFINITION() {
        EnumValue item = new EnumValue();
        item.setName("FRAGMENT_DEFINITION");
        item.setDescription("Indicates the directive is valid on fragment definitions.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$FRAGMENT_SPREAD() {
        EnumValue item = new EnumValue();
        item.setName("FRAGMENT_SPREAD");
        item.setDescription("Indicates the directive is valid on fragment spreads.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$INLINE_FRAGMENT() {
        EnumValue item = new EnumValue();
        item.setName("INLINE_FRAGMENT");
        item.setDescription("Indicates the directive is valid on inline fragments.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$VARIABLE_DEFINITION() {
        EnumValue item = new EnumValue();
        item.setName("VARIABLE_DEFINITION");
        item.setDescription("Indicates the directive is valid on variable definitions.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$SCHEMA() {
        EnumValue item = new EnumValue();
        item.setName("SCHEMA");
        item.setDescription("Indicates the directive is valid on a schema SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$SCALAR() {
        EnumValue item = new EnumValue();
        item.setName("SCALAR");
        item.setDescription("Indicates the directive is valid on a scalar SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$OBJECT() {
        EnumValue item = new EnumValue();
        item.setName("OBJECT");
        item.setDescription("Indicates the directive is valid on an object SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$FIELD_DEFINITION() {
        EnumValue item = new EnumValue();
        item.setName("FIELD_DEFINITION");
        item.setDescription("Indicates the directive is valid on a field SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$ARGUMENT_DEFINITION() {
        EnumValue item = new EnumValue();
        item.setName("ARGUMENT_DEFINITION");
        item.setDescription("Indicates the directive is valid on a field argument SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$INTERFACE() {
        EnumValue item = new EnumValue();
        item.setName("INTERFACE");
        item.setDescription("Indicates the directive is valid on an interface SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$UNION() {
        EnumValue item = new EnumValue();
        item.setName("UNION");
        item.setDescription("Indicates the directive is valid on an union SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$ENUM() {
        EnumValue item = new EnumValue();
        item.setName("ENUM");
        item.setDescription("Indicates the directive is valid on an enum SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$ENUM_VALUE() {
        EnumValue item = new EnumValue();
        item.setName("ENUM_VALUE");
        item.setDescription("Indicates the directive is valid on an enum value SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$INPUT_OBJECT() {
        EnumValue item = new EnumValue();
        item.setName("INPUT_OBJECT");
        item.setDescription("Indicates the directive is valid on an input object SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__DirectiveLocation$INPUT_FIELD_DEFINITION() {
        EnumValue item = new EnumValue();
        item.setName("INPUT_FIELD_DEFINITION");
        item.setDescription("Indicates the directive is valid on an input object field SDL definition.");
        item.setIsDeprecated(false);
        return item;
    }

    public static Type create$__EnumValue() {
        Field fields001 = create$__EnumValue$name();
        Field fields002 = create$__EnumValue$description();
        Field fields003 = create$__EnumValue$isDeprecated();
        Field fields004 = create$__EnumValue$deprecationReason();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("__EnumValue");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$__EnumValue$name() {
        TypeRef type001 = create$__EnumValue$name$NON_NULL();
        Field item = new Field();
        item.setName("name");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__EnumValue$name$NON_NULL() {
        TypeRef ofType001 = create$__EnumValue$name$NON_NULL$String();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__EnumValue$name$NON_NULL$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__EnumValue$description() {
        TypeRef type001 = create$__EnumValue$description$String();
        Field item = new Field();
        item.setName("description");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__EnumValue$description$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__EnumValue$isDeprecated() {
        TypeRef type001 = create$__EnumValue$isDeprecated$NON_NULL();
        Field item = new Field();
        item.setName("isDeprecated");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__EnumValue$isDeprecated$NON_NULL() {
        TypeRef ofType001 = create$__EnumValue$isDeprecated$NON_NULL$Boolean();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__EnumValue$isDeprecated$NON_NULL$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static Field create$__EnumValue$deprecationReason() {
        TypeRef type001 = create$__EnumValue$deprecationReason$String();
        Field item = new Field();
        item.setName("deprecationReason");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__EnumValue$deprecationReason$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$__Field() {
        Field fields001 = create$__Field$name();
        Field fields002 = create$__Field$description();
        Field fields003 = create$__Field$args();
        Field fields004 = create$__Field$type();
        Field fields005 = create$__Field$isDeprecated();
        Field fields006 = create$__Field$deprecationReason();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("__Field");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004, //
                fields005, //
                fields006));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$__Field$name() {
        TypeRef type001 = create$__Field$name$NON_NULL();
        Field item = new Field();
        item.setName("name");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Field$name$NON_NULL() {
        TypeRef ofType001 = create$__Field$name$NON_NULL$String();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Field$name$NON_NULL$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Field$description() {
        TypeRef type001 = create$__Field$description$String();
        Field item = new Field();
        item.setName("description");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Field$description$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Field$args() {
        InputValue args001 = create$__Field$args$includeDeprecated();
        TypeRef type001 = create$__Field$args$NON_NULL();
        Field item = new Field();
        item.setName("args");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$__Field$args$includeDeprecated() {
        TypeRef type001 = create$__Field$args$includeDeprecated$Boolean();
        InputValue item = new InputValue();
        item.setName("includeDeprecated");
        item.setIsDeprecated(false);
        item.setType(type001);
        item.setDefaultValue("false");
        return item;
    }

    public static TypeRef create$__Field$args$includeDeprecated$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static TypeRef create$__Field$args$NON_NULL() {
        TypeRef ofType001 = create$__Field$args$NON_NULL$LIST();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Field$args$NON_NULL$LIST() {
        TypeRef ofType001 = create$__Field$args$NON_NULL$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Field$args$NON_NULL$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Field$args$NON_NULL$LIST$NON_NULL$__InputValue();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Field$args$NON_NULL$LIST$NON_NULL$__InputValue() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__InputValue");
        return item;
    }

    public static Field create$__Field$type() {
        TypeRef type001 = create$__Field$type$NON_NULL();
        Field item = new Field();
        item.setName("type");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Field$type$NON_NULL() {
        TypeRef ofType001 = create$__Field$type$NON_NULL$__Type();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Field$type$NON_NULL$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__Field$isDeprecated() {
        TypeRef type001 = create$__Field$isDeprecated$NON_NULL();
        Field item = new Field();
        item.setName("isDeprecated");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Field$isDeprecated$NON_NULL() {
        TypeRef ofType001 = create$__Field$isDeprecated$NON_NULL$Boolean();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Field$isDeprecated$NON_NULL$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static Field create$__Field$deprecationReason() {
        TypeRef type001 = create$__Field$deprecationReason$String();
        Field item = new Field();
        item.setName("deprecationReason");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Field$deprecationReason$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$__InputValue() {
        Field fields001 = create$__InputValue$name();
        Field fields002 = create$__InputValue$description();
        Field fields003 = create$__InputValue$type();
        Field fields004 = create$__InputValue$defaultValue();
        Field fields005 = create$__InputValue$isDeprecated();
        Field fields006 = create$__InputValue$deprecationReason();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("__InputValue");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004, //
                fields005, //
                fields006));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$__InputValue$name() {
        TypeRef type001 = create$__InputValue$name$NON_NULL();
        Field item = new Field();
        item.setName("name");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__InputValue$name$NON_NULL() {
        TypeRef ofType001 = create$__InputValue$name$NON_NULL$String();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__InputValue$name$NON_NULL$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__InputValue$description() {
        TypeRef type001 = create$__InputValue$description$String();
        Field item = new Field();
        item.setName("description");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__InputValue$description$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__InputValue$type() {
        TypeRef type001 = create$__InputValue$type$NON_NULL();
        Field item = new Field();
        item.setName("type");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__InputValue$type$NON_NULL() {
        TypeRef ofType001 = create$__InputValue$type$NON_NULL$__Type();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__InputValue$type$NON_NULL$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__InputValue$defaultValue() {
        TypeRef type001 = create$__InputValue$defaultValue$String();
        Field item = new Field();
        item.setName("defaultValue");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__InputValue$defaultValue$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__InputValue$isDeprecated() {
        TypeRef type001 = create$__InputValue$isDeprecated$Boolean();
        Field item = new Field();
        item.setName("isDeprecated");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__InputValue$isDeprecated$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static Field create$__InputValue$deprecationReason() {
        TypeRef type001 = create$__InputValue$deprecationReason$String();
        Field item = new Field();
        item.setName("deprecationReason");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__InputValue$deprecationReason$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$__Schema() {
        Field fields001 = create$__Schema$description();
        Field fields002 = create$__Schema$types();
        Field fields003 = create$__Schema$queryType();
        Field fields004 = create$__Schema$mutationType();
        Field fields005 = create$__Schema$directives();
        Field fields006 = create$__Schema$subscriptionType();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("__Schema");
        item.setDescription("A GraphQL Introspection defines the capabilities of a GraphQL server. It exposes all available types and directives on the server, the entry points for query, mutation, and subscription operations.");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004, //
                fields005, //
                fields006));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$__Schema$description() {
        TypeRef type001 = create$__Schema$description$String();
        Field item = new Field();
        item.setName("description");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Schema$description$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Schema$types() {
        TypeRef type001 = create$__Schema$types$NON_NULL();
        Field item = new Field();
        item.setName("types");
        item.setDescription("A list of all types supported by this server.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Schema$types$NON_NULL() {
        TypeRef ofType001 = create$__Schema$types$NON_NULL$LIST();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Schema$types$NON_NULL$LIST() {
        TypeRef ofType001 = create$__Schema$types$NON_NULL$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Schema$types$NON_NULL$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Schema$types$NON_NULL$LIST$NON_NULL$__Type();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Schema$types$NON_NULL$LIST$NON_NULL$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__Schema$queryType() {
        TypeRef type001 = create$__Schema$queryType$NON_NULL();
        Field item = new Field();
        item.setName("queryType");
        item.setDescription("The type that query operations will be rooted at.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Schema$queryType$NON_NULL() {
        TypeRef ofType001 = create$__Schema$queryType$NON_NULL$__Type();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Schema$queryType$NON_NULL$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__Schema$mutationType() {
        TypeRef type001 = create$__Schema$mutationType$__Type();
        Field item = new Field();
        item.setName("mutationType");
        item.setDescription("If this server supports mutation, the type that mutation operations will be rooted at.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Schema$mutationType$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__Schema$directives() {
        TypeRef type001 = create$__Schema$directives$NON_NULL();
        Field item = new Field();
        item.setName("directives");
        item.setDescription("'A list of all directives supported by this server.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Schema$directives$NON_NULL() {
        TypeRef ofType001 = create$__Schema$directives$NON_NULL$LIST();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Schema$directives$NON_NULL$LIST() {
        TypeRef ofType001 = create$__Schema$directives$NON_NULL$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Schema$directives$NON_NULL$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Schema$directives$NON_NULL$LIST$NON_NULL$__Directive();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Schema$directives$NON_NULL$LIST$NON_NULL$__Directive() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Directive");
        return item;
    }

    public static Field create$__Schema$subscriptionType() {
        TypeRef type001 = create$__Schema$subscriptionType$__Type();
        Field item = new Field();
        item.setName("subscriptionType");
        item.setDescription("'If this server support subscription, the type that subscription operations will be rooted at.");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Schema$subscriptionType$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Type create$__Type() {
        Field fields001 = create$__Type$kind();
        Field fields002 = create$__Type$name();
        Field fields003 = create$__Type$description();
        Field fields004 = create$__Type$fields();
        Field fields005 = create$__Type$interfaces();
        Field fields006 = create$__Type$possibleTypes();
        Field fields007 = create$__Type$enumValues();
        Field fields008 = create$__Type$inputFields();
        Field fields009 = create$__Type$ofType();
        Field fields010 = create$__Type$isOneOf();
        Field fields011 = create$__Type$specifiedByURL();
        Field fields012 = create$__Type$specifiedByUrl();
        Type item = new Type();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        item.setFields(Arrays.asList( //
                fields001, //
                fields002, //
                fields003, //
                fields004, //
                fields005, //
                fields006, //
                fields007, //
                fields008, //
                fields009, //
                fields010, //
                fields011, //
                fields012));
        item.setInterfaces(Arrays.asList());
        return item;
    }

    public static Field create$__Type$kind() {
        TypeRef type001 = create$__Type$kind$NON_NULL();
        Field item = new Field();
        item.setName("kind");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$kind$NON_NULL() {
        TypeRef ofType001 = create$__Type$kind$NON_NULL$__TypeKind();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$kind$NON_NULL$__TypeKind() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.ENUM);
        item.setName("__TypeKind");
        return item;
    }

    public static Field create$__Type$name() {
        TypeRef type001 = create$__Type$name$String();
        Field item = new Field();
        item.setName("name");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$name$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Type$description() {
        TypeRef type001 = create$__Type$description$String();
        Field item = new Field();
        item.setName("description");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$description$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Type$fields() {
        InputValue args001 = create$__Type$fields$includeDeprecated();
        TypeRef type001 = create$__Type$fields$LIST();
        Field item = new Field();
        item.setName("fields");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$__Type$fields$includeDeprecated() {
        TypeRef type001 = create$__Type$fields$includeDeprecated$Boolean();
        InputValue item = new InputValue();
        item.setName("includeDeprecated");
        item.setIsDeprecated(false);
        item.setType(type001);
        item.setDefaultValue("false");
        return item;
    }

    public static TypeRef create$__Type$fields$includeDeprecated$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static TypeRef create$__Type$fields$LIST() {
        TypeRef ofType001 = create$__Type$fields$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$fields$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Type$fields$LIST$NON_NULL$__Field();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$fields$LIST$NON_NULL$__Field() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Field");
        return item;
    }

    public static Field create$__Type$interfaces() {
        TypeRef type001 = create$__Type$interfaces$LIST();
        Field item = new Field();
        item.setName("interfaces");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$interfaces$LIST() {
        TypeRef ofType001 = create$__Type$interfaces$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$interfaces$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Type$interfaces$LIST$NON_NULL$__Type();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$interfaces$LIST$NON_NULL$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__Type$possibleTypes() {
        TypeRef type001 = create$__Type$possibleTypes$LIST();
        Field item = new Field();
        item.setName("possibleTypes");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$possibleTypes$LIST() {
        TypeRef ofType001 = create$__Type$possibleTypes$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$possibleTypes$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Type$possibleTypes$LIST$NON_NULL$__Type();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$possibleTypes$LIST$NON_NULL$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__Type$enumValues() {
        InputValue args001 = create$__Type$enumValues$includeDeprecated();
        TypeRef type001 = create$__Type$enumValues$LIST();
        Field item = new Field();
        item.setName("enumValues");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$__Type$enumValues$includeDeprecated() {
        TypeRef type001 = create$__Type$enumValues$includeDeprecated$Boolean();
        InputValue item = new InputValue();
        item.setName("includeDeprecated");
        item.setIsDeprecated(false);
        item.setType(type001);
        item.setDefaultValue("false");
        return item;
    }

    public static TypeRef create$__Type$enumValues$includeDeprecated$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static TypeRef create$__Type$enumValues$LIST() {
        TypeRef ofType001 = create$__Type$enumValues$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$enumValues$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Type$enumValues$LIST$NON_NULL$__EnumValue();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$enumValues$LIST$NON_NULL$__EnumValue() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__EnumValue");
        return item;
    }

    public static Field create$__Type$inputFields() {
        InputValue args001 = create$__Type$inputFields$includeDeprecated();
        TypeRef type001 = create$__Type$inputFields$LIST();
        Field item = new Field();
        item.setName("inputFields");
        item.setArgs(Arrays.asList( //
                args001));
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static InputValue create$__Type$inputFields$includeDeprecated() {
        TypeRef type001 = create$__Type$inputFields$includeDeprecated$Boolean();
        InputValue item = new InputValue();
        item.setName("includeDeprecated");
        item.setIsDeprecated(false);
        item.setType(type001);
        item.setDefaultValue("false");
        return item;
    }

    public static TypeRef create$__Type$inputFields$includeDeprecated$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static TypeRef create$__Type$inputFields$LIST() {
        TypeRef ofType001 = create$__Type$inputFields$LIST$NON_NULL();
        TypeRef item = new TypeRef();
        item.setKind(Kind.LIST);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$inputFields$LIST$NON_NULL() {
        TypeRef ofType001 = create$__Type$inputFields$LIST$NON_NULL$__InputValue();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$__Type$inputFields$LIST$NON_NULL$__InputValue() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__InputValue");
        return item;
    }

    public static Field create$__Type$ofType() {
        TypeRef type001 = create$__Type$ofType$__Type();
        Field item = new Field();
        item.setName("ofType");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$ofType$__Type() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.OBJECT);
        item.setName("__Type");
        return item;
    }

    public static Field create$__Type$isOneOf() {
        TypeRef type001 = create$__Type$isOneOf$Boolean();
        Field item = new Field();
        item.setName("isOneOf");
        item.setDescription("This field is considered experimental because it has not yet been ratified in the graphql specification");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$isOneOf$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static Field create$__Type$specifiedByURL() {
        TypeRef type001 = create$__Type$specifiedByURL$String();
        Field item = new Field();
        item.setName("specifiedByURL");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(false);
        return item;
    }

    public static TypeRef create$__Type$specifiedByURL$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Field create$__Type$specifiedByUrl() {
        TypeRef type001 = create$__Type$specifiedByUrl$String();
        Field item = new Field();
        item.setName("specifiedByUrl");
        item.setArgs(Arrays.asList());
        item.setType(type001);
        item.setIsDeprecated(true);
        item.setDeprecationReason("This legacy name has been replaced by `specifiedByURL`");
        return item;
    }

    public static TypeRef create$__Type$specifiedByUrl$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Type create$__TypeKind() {
        EnumValue enumValues001 = create$__TypeKind$SCALAR();
        EnumValue enumValues002 = create$__TypeKind$OBJECT();
        EnumValue enumValues003 = create$__TypeKind$INTERFACE();
        EnumValue enumValues004 = create$__TypeKind$UNION();
        EnumValue enumValues005 = create$__TypeKind$ENUM();
        EnumValue enumValues006 = create$__TypeKind$INPUT_OBJECT();
        EnumValue enumValues007 = create$__TypeKind$LIST();
        EnumValue enumValues008 = create$__TypeKind$NON_NULL();
        Type item = new Type();
        item.setKind(Kind.ENUM);
        item.setName("__TypeKind");
        item.setDescription("An enum describing what kind of type a given __Type is");
        item.setEnumValues(Arrays.asList( //
                enumValues001, //
                enumValues002, //
                enumValues003, //
                enumValues004, //
                enumValues005, //
                enumValues006, //
                enumValues007, //
                enumValues008));
        return item;
    }

    public static EnumValue create$__TypeKind$SCALAR() {
        EnumValue item = new EnumValue();
        item.setName("SCALAR");
        item.setDescription("Indicates this type is a scalar. 'specifiedByURL' is a valid field");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__TypeKind$OBJECT() {
        EnumValue item = new EnumValue();
        item.setName("OBJECT");
        item.setDescription("Indicates this type is an object. `fields` and `interfaces` are valid fields.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__TypeKind$INTERFACE() {
        EnumValue item = new EnumValue();
        item.setName("INTERFACE");
        item.setDescription("Indicates this type is an interface. `fields` and `possibleTypes` are valid fields.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__TypeKind$UNION() {
        EnumValue item = new EnumValue();
        item.setName("UNION");
        item.setDescription("Indicates this type is a union. `possibleTypes` is a valid field.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__TypeKind$ENUM() {
        EnumValue item = new EnumValue();
        item.setName("ENUM");
        item.setDescription("Indicates this type is an enum. `enumValues` is a valid field.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__TypeKind$INPUT_OBJECT() {
        EnumValue item = new EnumValue();
        item.setName("INPUT_OBJECT");
        item.setDescription("Indicates this type is an input object. `inputFields` is a valid field.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__TypeKind$LIST() {
        EnumValue item = new EnumValue();
        item.setName("LIST");
        item.setDescription("Indicates this type is a list. `ofType` is a valid field.");
        item.setIsDeprecated(false);
        return item;
    }

    public static EnumValue create$__TypeKind$NON_NULL() {
        EnumValue item = new EnumValue();
        item.setName("NON_NULL");
        item.setDescription("Indicates this type is a non-null. `ofType` is a valid field.");
        item.setIsDeprecated(false);
        return item;
    }

    public static Directive create$include() {
        InputValue args001 = create$include$if();
        Directive item = new Directive();
        item.setName("include");
        item.setDescription("Directs the executor to include this field or fragment only when the `if` argument is true");
        item.setIsRepeatable(false);
        item.setLocations(Arrays.asList("FIELD", "FRAGMENT_SPREAD", "INLINE_FRAGMENT"));
        item.setArgs(Arrays.asList( //
                args001));
        return item;
    }

    public static InputValue create$include$if() {
        TypeRef type001 = create$include$if$NON_NULL();
        InputValue item = new InputValue();
        item.setName("if");
        item.setDescription("Included when true.");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$include$if$NON_NULL() {
        TypeRef ofType001 = create$include$if$NON_NULL$Boolean();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$include$if$NON_NULL$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static Directive create$skip() {
        InputValue args001 = create$skip$if();
        Directive item = new Directive();
        item.setName("skip");
        item.setDescription("Directs the executor to skip this field or fragment when the `if` argument is true.");
        item.setIsRepeatable(false);
        item.setLocations(Arrays.asList("FIELD", "FRAGMENT_SPREAD", "INLINE_FRAGMENT"));
        item.setArgs(Arrays.asList( //
                args001));
        return item;
    }

    public static InputValue create$skip$if() {
        TypeRef type001 = create$skip$if$NON_NULL();
        InputValue item = new InputValue();
        item.setName("if");
        item.setDescription("Skipped when true.");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$skip$if$NON_NULL() {
        TypeRef ofType001 = create$skip$if$NON_NULL$Boolean();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$skip$if$NON_NULL$Boolean() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Boolean");
        return item;
    }

    public static Directive create$deprecated() {
        InputValue args001 = create$deprecated$reason();
        Directive item = new Directive();
        item.setName("deprecated");
        item.setDescription("Marks the field, argument, input field or enum value as deprecated");
        item.setIsRepeatable(false);
        item.setLocations(Arrays.asList("FIELD_DEFINITION", "ARGUMENT_DEFINITION", "ENUM_VALUE", "INPUT_FIELD_DEFINITION"));
        item.setArgs(Arrays.asList( //
                args001));
        return item;
    }

    public static InputValue create$deprecated$reason() {
        TypeRef type001 = create$deprecated$reason$String();
        InputValue item = new InputValue();
        item.setName("reason");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$deprecated$reason$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Directive create$constraint() {
        InputValue args001 = create$constraint$min();
        InputValue args002 = create$constraint$max();
        InputValue args003 = create$constraint$minLength();
        InputValue args004 = create$constraint$maxFloat();
        InputValue args005 = create$constraint$format();
        InputValue args006 = create$constraint$pattern();
        InputValue args007 = create$constraint$minFloat();
        InputValue args008 = create$constraint$maxLength();
        Directive item = new Directive();
        item.setName("constraint");
        item.setDescription("Indicates a Bean Validation constraint");
        item.setIsRepeatable(true);
        item.setLocations(Arrays.asList("ARGUMENT_DEFINITION", "INPUT_FIELD_DEFINITION"));
        item.setArgs(Arrays.asList( //
                args001, //
                args002, //
                args003, //
                args004, //
                args005, //
                args006, //
                args007, //
                args008));
        return item;
    }

    public static InputValue create$constraint$min() {
        TypeRef type001 = create$constraint$min$BigInteger();
        InputValue item = new InputValue();
        item.setName("min");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$min$BigInteger() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("BigInteger");
        return item;
    }

    public static InputValue create$constraint$max() {
        TypeRef type001 = create$constraint$max$BigInteger();
        InputValue item = new InputValue();
        item.setName("max");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$max$BigInteger() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("BigInteger");
        return item;
    }

    public static InputValue create$constraint$minLength() {
        TypeRef type001 = create$constraint$minLength$Int();
        InputValue item = new InputValue();
        item.setName("minLength");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$minLength$Int() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Int");
        return item;
    }

    public static InputValue create$constraint$maxFloat() {
        TypeRef type001 = create$constraint$maxFloat$BigDecimal();
        InputValue item = new InputValue();
        item.setName("maxFloat");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$maxFloat$BigDecimal() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("BigDecimal");
        return item;
    }

    public static InputValue create$constraint$format() {
        TypeRef type001 = create$constraint$format$String();
        InputValue item = new InputValue();
        item.setName("format");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$format$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static InputValue create$constraint$pattern() {
        TypeRef type001 = create$constraint$pattern$String();
        InputValue item = new InputValue();
        item.setName("pattern");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$pattern$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static InputValue create$constraint$minFloat() {
        TypeRef type001 = create$constraint$minFloat$BigDecimal();
        InputValue item = new InputValue();
        item.setName("minFloat");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$minFloat$BigDecimal() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("BigDecimal");
        return item;
    }

    public static InputValue create$constraint$maxLength() {
        TypeRef type001 = create$constraint$maxLength$Int();
        InputValue item = new InputValue();
        item.setName("maxLength");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$constraint$maxLength$Int() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("Int");
        return item;
    }

    public static Directive create$rolesAllowed() {
        InputValue args001 = create$rolesAllowed$value();
        Directive item = new Directive();
        item.setName("rolesAllowed");
        item.setDescription("Used to specify the role required to execute a given field or operation.");
        item.setIsRepeatable(false);
        item.setLocations(Arrays.asList("FIELD_DEFINITION"));
        item.setArgs(Arrays.asList( //
                args001));
        return item;
    }

    public static InputValue create$rolesAllowed$value() {
        TypeRef type001 = create$rolesAllowed$value$String();
        InputValue item = new InputValue();
        item.setName("value");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$rolesAllowed$value$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }

    public static Directive create$oneOf() {
        Directive item = new Directive();
        item.setName("oneOf");
        item.setDescription("Indicates an Input Object is a OneOf Input Object.");
        item.setIsRepeatable(false);
        item.setLocations(Arrays.asList("INPUT_OBJECT"));
        item.setArgs(Arrays.asList());
        return item;
    }

    public static Directive create$specifiedBy() {
        InputValue args001 = create$specifiedBy$url();
        Directive item = new Directive();
        item.setName("specifiedBy");
        item.setDescription("Exposes a URL that specifies the behaviour of this scalar.");
        item.setIsRepeatable(false);
        item.setLocations(Arrays.asList("SCALAR"));
        item.setArgs(Arrays.asList( //
                args001));
        return item;
    }

    public static InputValue create$specifiedBy$url() {
        TypeRef type001 = create$specifiedBy$url$NON_NULL();
        InputValue item = new InputValue();
        item.setName("url");
        item.setDescription("The URL that specifies the behaviour of this scalar.");
        item.setIsDeprecated(false);
        item.setType(type001);
        return item;
    }

    public static TypeRef create$specifiedBy$url$NON_NULL() {
        TypeRef ofType001 = create$specifiedBy$url$NON_NULL$String();
        TypeRef item = new TypeRef();
        item.setKind(Kind.NON_NULL);
        item.setOfType(ofType001);
        return item;
    }

    public static TypeRef create$specifiedBy$url$NON_NULL$String() {
        TypeRef item = new TypeRef();
        item.setKind(Kind.SCALAR);
        item.setName("String");
        return item;
    }
}
