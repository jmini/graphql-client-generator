package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A superpower that a superhero possesses
 */
public class SuperpowerCgBuilder extends CgTypeBuilder<SuperpowerCgBuilder> {

    public SuperpowerCgBuilder() {
        super("Superpower");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SuperpowerCgBuilder $_addAllFields() {
        $_field("name");
        return this;
    }

    /**
     * The name of the superpower that a superherow has
     */
    public SuperpowerCgBuilder name() {
        return $_field("name");
    }

    /**
     * The name of the superpower that a superherow has
     */
    public SuperpowerCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
