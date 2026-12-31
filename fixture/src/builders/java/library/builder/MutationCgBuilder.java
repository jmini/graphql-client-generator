package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class MutationCgBuilder extends CgTypeBuilder<MutationCgBuilder> {

    public MutationCgBuilder() {
        super("Mutation");
    }

    public MutationCgBuilder addBook(Consumer<AddBookPayloadCgBuilder> selection) {
        return $_field("addBook", new AddBookPayloadCgBuilder(), selection);
    }

    public MutationCgBuilder addBook(AddBookPayloadCgBuilder selection) {
        return $_field("addBook", selection);
    }

    public MutationCgBuilder addBook(Consumer<AddBookPayloadCgBuilder> selection, Consumer<AddBookArgs> options) {
        return $_field("addBook", new AddBookPayloadCgBuilder(), selection, new AddBookArgs(), options);
    }

    public MutationCgBuilder addBook(AddBookPayloadCgBuilder selection, Consumer<AddBookArgs> options) {
        return $_field("addBook", selection, new AddBookArgs(), options);
    }

    public MutationCgBuilder updateBook(Consumer<UpdateBookPayloadCgBuilder> selection) {
        return $_field("updateBook", new UpdateBookPayloadCgBuilder(), selection);
    }

    public MutationCgBuilder updateBook(UpdateBookPayloadCgBuilder selection) {
        return $_field("updateBook", selection);
    }

    public MutationCgBuilder updateBook(Consumer<UpdateBookPayloadCgBuilder> selection, Consumer<UpdateBookArgs> options) {
        return $_field("updateBook", new UpdateBookPayloadCgBuilder(), selection, new UpdateBookArgs(), options);
    }

    public MutationCgBuilder updateBook(UpdateBookPayloadCgBuilder selection, Consumer<UpdateBookArgs> options) {
        return $_field("updateBook", selection, new UpdateBookArgs(), options);
    }

    /**
     * Arguments of <code>addBook</code>. The required ones are always parameters of the method.
     */
    public static class AddBookArgs extends CgFieldBuilder<AddBookArgs> {

        public AddBookArgs $_addAllArgs() {
            $_arg("input");
            return this;
        }

        public AddBookArgs input() {
            return $_arg("input");
        }

        public AddBookArgs input(Consumer<AddBookInputCgBuilder> selection) {
            return $_arg("input", new AddBookInputCgBuilder(), selection);
        }

        public AddBookArgs input(Consumer<AddBookInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("input", new AddBookInputCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>updateBook</code>. The required ones are always parameters of the method.
     */
    public static class UpdateBookArgs extends CgFieldBuilder<UpdateBookArgs> {

        public UpdateBookArgs $_addAllArgs() {
            $_arg("input");
            return this;
        }

        public UpdateBookArgs input() {
            return $_arg("input");
        }

        public UpdateBookArgs input(Consumer<UpdateBookInputCgBuilder> selection) {
            return $_arg("input", new UpdateBookInputCgBuilder(), selection);
        }

        public UpdateBookArgs input(Consumer<UpdateBookInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("input", new UpdateBookInputCgBuilder(), selection, options);
        }
    }
}
