package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Mutation root
 */
public class MutationCgBuilder extends CgTypeBuilder<MutationCgBuilder> {

    public MutationCgBuilder() {
        super("Mutation");
    }

    public MutationCgBuilder createSuperhero(Consumer<SuperheroCgBuilder> selection) {
        return $_field("createSuperhero", new SuperheroCgBuilder(), selection);
    }

    public MutationCgBuilder createSuperhero(SuperheroCgBuilder selection) {
        return $_field("createSuperhero", selection);
    }

    public MutationCgBuilder createSuperhero(Consumer<SuperheroCgBuilder> selection, Consumer<CreateSuperheroArgs> options) {
        return $_field("createSuperhero", new SuperheroCgBuilder(), selection, new CreateSuperheroArgs(), options);
    }

    public MutationCgBuilder createSuperhero(SuperheroCgBuilder selection, Consumer<CreateSuperheroArgs> options) {
        return $_field("createSuperhero", selection, new CreateSuperheroArgs(), options);
    }

    /**
     * Arguments of <code>createSuperhero</code>. The required ones are always parameters of the method.
     */
    public static class CreateSuperheroArgs extends CgFieldBuilder<CreateSuperheroArgs> {

        public CreateSuperheroArgs $_addAllArgs() {
            $_arg("superhero");
            return this;
        }

        public CreateSuperheroArgs superhero() {
            return $_arg("superhero");
        }

        public CreateSuperheroArgs superhero(Consumer<SuperheroInputCgBuilder> selection) {
            return $_arg("superhero", new SuperheroInputCgBuilder(), selection);
        }

        public CreateSuperheroArgs superhero(Consumer<SuperheroInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("superhero", new SuperheroInputCgBuilder(), selection, options);
        }
    }
}
