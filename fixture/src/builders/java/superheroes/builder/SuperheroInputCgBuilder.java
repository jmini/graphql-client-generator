package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Representation of a Superhero
 */
public class SuperheroInputCgBuilder extends CgInputBuilder<SuperheroInputCgBuilder> {

    public SuperheroInputCgBuilder() {
        super("SuperheroInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SuperheroInputCgBuilder $_addAllFields() {
        $_field("city");
        $_field("gender");
        $_field("name");
        return this;
    }

    /**
     * The city where the superhero is based or operates
     */
    public SuperheroInputCgBuilder city() {
        return $_field("city");
    }

    /**
     * The city where the superhero is based or operates
     */
    public SuperheroInputCgBuilder city(Consumer<CityInputCgBuilder> selection) {
        return $_field("city", new CityInputCgBuilder(), selection);
    }

    /**
     * The city where the superhero is based or operates
     */
    public SuperheroInputCgBuilder city(Consumer<CityInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("city", new CityInputCgBuilder(), selection, options);
    }

    /**
     * The gender of the superhero
     */
    public SuperheroInputCgBuilder gender() {
        return $_field("gender");
    }

    /**
     * The gender of the superhero
     */
    public SuperheroInputCgBuilder gender(Consumer<CgInputFieldBuilder> options) {
        return $_field("gender", options);
    }

    /**
     * The name of the superhero
     */
    public SuperheroInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * The name of the superhero
     */
    public SuperheroInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }
}
