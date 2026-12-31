package superheroes.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.SelectedOperations;

/**
 * Selects the operations of a client.
 */
public class SuperheroesCg {

    private QueryCgBuilder query = new QueryCgBuilder();

    private MutationCgBuilder mutation = new MutationCgBuilder();

    public SuperheroesCg query(Consumer<QueryCgBuilder> selection) {
        selection.accept(this.query);
        return this;
    }

    public SuperheroesCg mutation(Consumer<MutationCgBuilder> selection) {
        selection.accept(this.mutation);
        return this;
    }

    public SelectedOperations build() {
        return new SelectedOperations(this.query.$_build(), this.mutation.$_build());
    }
}
