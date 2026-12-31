package countries.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.SelectedOperations;

/**
 * Selects the operations of a client.
 */
public class CountriesCg {

    private QueryCgBuilder query = new QueryCgBuilder();

    public CountriesCg query(Consumer<QueryCgBuilder> selection) {
        selection.accept(this.query);
        return this;
    }

    public SelectedOperations build() {
        return new SelectedOperations(this.query.$_build(), null);
    }
}
