package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a Superhero
 */
public class SuperheroCgBuilder extends CgTypeBuilder<SuperheroCgBuilder> {

    public SuperheroCgBuilder() {
        super("Superhero");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SuperheroCgBuilder $_addAllFields() {
        $_field("gender");
        $_field("name");
        return this;
    }

    /**
     * A list of abilities the superhero possesses, which can be superpowers or general attributes
     */
    public SuperheroCgBuilder abilities(Consumer<AbilityCgBuilder> selection) {
        return $_field("abilities", new AbilityCgBuilder(), selection);
    }

    /**
     * A list of abilities the superhero possesses, which can be superpowers or general attributes
     */
    public SuperheroCgBuilder abilities(AbilityCgBuilder selection) {
        return $_field("abilities", selection);
    }

    /**
     * A list of abilities the superhero possesses, which can be superpowers or general attributes
     */
    public SuperheroCgBuilder abilities(Consumer<AbilityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("abilities", new AbilityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of abilities the superhero possesses, which can be superpowers or general attributes
     */
    public SuperheroCgBuilder abilities(AbilityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("abilities", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The city where the superhero is based or operates
     */
    public SuperheroCgBuilder city(Consumer<CityCgBuilder> selection) {
        return $_field("city", new CityCgBuilder(), selection);
    }

    /**
     * The city where the superhero is based or operates
     */
    public SuperheroCgBuilder city(CityCgBuilder selection) {
        return $_field("city", selection);
    }

    /**
     * The city where the superhero is based or operates
     */
    public SuperheroCgBuilder city(Consumer<CityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("city", new CityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The city where the superhero is based or operates
     */
    public SuperheroCgBuilder city(CityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("city", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The gender of the superhero
     */
    public SuperheroCgBuilder gender() {
        return $_field("gender");
    }

    /**
     * The gender of the superhero
     */
    public SuperheroCgBuilder gender(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gender", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The name of the superhero
     */
    public SuperheroCgBuilder name() {
        return $_field("name");
    }

    /**
     * The name of the superhero
     */
    public SuperheroCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
