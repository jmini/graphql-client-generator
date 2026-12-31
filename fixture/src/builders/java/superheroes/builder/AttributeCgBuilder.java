package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A general attribute that a superhero possesses
 */
public class AttributeCgBuilder extends CgTypeBuilder<AttributeCgBuilder> {

    public AttributeCgBuilder() {
        super("Attribute");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AttributeCgBuilder $_addAllFields() {
        $_field("motivation");
        $_field("name");
        $_field("rating");
        return this;
    }

    /**
     * Explanation why the rating is given
     */
    public AttributeCgBuilder motivation() {
        return $_field("motivation");
    }

    /**
     * Explanation why the rating is given
     */
    public AttributeCgBuilder motivation(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("motivation", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Attribute name (e.g. intelligence, strength, speed ...) that describes a superhero
     */
    public AttributeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Attribute name (e.g. intelligence, strength, speed ...) that describes a superhero
     */
    public AttributeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value from 0-100 indicating their rating for that particular attribute
     */
    public AttributeCgBuilder rating() {
        return $_field("rating");
    }

    /**
     * Value from 0-100 indicating their rating for that particular attribute
     */
    public AttributeCgBuilder rating(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rating", new CgFieldBuilder.WithoutArgs(), options);
    }
}
