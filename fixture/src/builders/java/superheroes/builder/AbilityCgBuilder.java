package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An ability that a superhero possesses, which can be either a superpower or a general attribute
 */
public class AbilityCgBuilder extends CgTypeBuilder<AbilityCgBuilder> {

    public AbilityCgBuilder() {
        super("Ability");
    }

    public AbilityCgBuilder $_onAttribute(Consumer<AttributeCgBuilder> selection) {
        return $_on(new AttributeCgBuilder(), selection);
    }

    public AbilityCgBuilder $_onAttribute(AttributeCgBuilder selection) {
        return $_on(selection);
    }

    public AbilityCgBuilder $_onSuperpower(Consumer<SuperpowerCgBuilder> selection) {
        return $_on(new SuperpowerCgBuilder(), selection);
    }

    public AbilityCgBuilder $_onSuperpower(SuperpowerCgBuilder selection) {
        return $_on(selection);
    }
}
