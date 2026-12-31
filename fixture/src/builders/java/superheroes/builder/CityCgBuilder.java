package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * City where a superhero is located or operates
 */
public class CityCgBuilder extends CgTypeBuilder<CityCgBuilder> {

    public CityCgBuilder() {
        super("City");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CityCgBuilder $_addAllFields() {
        $_field("name");
        $_field("symbol");
        return this;
    }

    /**
     * The name of the city
     */
    public CityCgBuilder name() {
        return $_field("name");
    }

    /**
     * The name of the city
     */
    public CityCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A short abbreviation or symbolic representation of the city
     */
    public CityCgBuilder symbol() {
        return $_field("symbol");
    }

    /**
     * A short abbreviation or symbolic representation of the city
     */
    public CityCgBuilder symbol(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("symbol", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CityCgBuilder superheroes(Consumer<SuperheroCgBuilder> selection) {
        return $_field("superheroes", new SuperheroCgBuilder(), selection);
    }

    public CityCgBuilder superheroes(SuperheroCgBuilder selection) {
        return $_field("superheroes", selection);
    }

    public CityCgBuilder superheroes(Consumer<SuperheroCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("superheroes", new SuperheroCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public CityCgBuilder superheroes(SuperheroCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("superheroes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
