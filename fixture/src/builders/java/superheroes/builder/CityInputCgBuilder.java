package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * City where a superhero is located or operates
 */
public class CityInputCgBuilder extends CgInputBuilder<CityInputCgBuilder> {

    public CityInputCgBuilder() {
        super("CityInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CityInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("symbol");
        return this;
    }

    /**
     * The name of the city
     */
    public CityInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * The name of the city
     */
    public CityInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * A short abbreviation or symbolic representation of the city
     */
    public CityInputCgBuilder symbol() {
        return $_field("symbol");
    }

    /**
     * A short abbreviation or symbolic representation of the city
     */
    public CityInputCgBuilder symbol(Consumer<CgInputFieldBuilder> options) {
        return $_field("symbol", options);
    }
}
