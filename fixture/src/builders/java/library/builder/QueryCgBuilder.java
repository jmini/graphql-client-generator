package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * What the superheroes schema does not have: arguments of nested fields, an interface, custom scalars
 */
public class QueryCgBuilder extends CgTypeBuilder<QueryCgBuilder> {

    public QueryCgBuilder() {
        super("Query");
    }

    /**
     * Find a node by its ID.
     */
    public QueryCgBuilder node(Consumer<NodeCgBuilder> selection) {
        return $_field("node", new NodeCgBuilder(), selection);
    }

    /**
     * Find a node by its ID.
     */
    public QueryCgBuilder node(NodeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * Find a node by its ID.
     */
    public QueryCgBuilder node(Consumer<NodeCgBuilder> selection, Consumer<NodeArgs> options) {
        return $_field("node", new NodeCgBuilder(), selection, new NodeArgs(), options);
    }

    /**
     * Find a node by its ID.
     */
    public QueryCgBuilder node(NodeCgBuilder selection, Consumer<NodeArgs> options) {
        return $_field("node", selection, new NodeArgs(), options);
    }

    public QueryCgBuilder nodes(Consumer<NodeCgBuilder> selection) {
        return $_field("nodes", new NodeCgBuilder(), selection);
    }

    public QueryCgBuilder nodes(NodeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    public QueryCgBuilder nodes(Consumer<NodeCgBuilder> selection, Consumer<NodesArgs> options) {
        return $_field("nodes", new NodeCgBuilder(), selection, new NodesArgs(), options);
    }

    public QueryCgBuilder nodes(NodeCgBuilder selection, Consumer<NodesArgs> options) {
        return $_field("nodes", selection, new NodesArgs(), options);
    }

    public QueryCgBuilder library(Consumer<LibraryCgBuilder> selection) {
        return $_field("library", new LibraryCgBuilder(), selection);
    }

    public QueryCgBuilder library(LibraryCgBuilder selection) {
        return $_field("library", selection);
    }

    public QueryCgBuilder library(Consumer<LibraryCgBuilder> selection, Consumer<LibraryArgs> options) {
        return $_field("library", new LibraryCgBuilder(), selection, new LibraryArgs(), options);
    }

    public QueryCgBuilder library(LibraryCgBuilder selection, Consumer<LibraryArgs> options) {
        return $_field("library", selection, new LibraryArgs(), options);
    }

    public QueryCgBuilder booksSince(Consumer<BookCgBuilder> selection) {
        return $_field("booksSince", new BookCgBuilder(), selection);
    }

    public QueryCgBuilder booksSince(BookCgBuilder selection) {
        return $_field("booksSince", selection);
    }

    public QueryCgBuilder booksSince(Consumer<BookCgBuilder> selection, Consumer<BooksSinceArgs> options) {
        return $_field("booksSince", new BookCgBuilder(), selection, new BooksSinceArgs(), options);
    }

    public QueryCgBuilder booksSince(BookCgBuilder selection, Consumer<BooksSinceArgs> options) {
        return $_field("booksSince", selection, new BooksSinceArgs(), options);
    }

    public QueryCgBuilder search(Consumer<SearchResultCgBuilder> selection) {
        return $_field("search", new SearchResultCgBuilder(), selection);
    }

    public QueryCgBuilder search(SearchResultCgBuilder selection) {
        return $_field("search", selection);
    }

    public QueryCgBuilder search(Consumer<SearchResultCgBuilder> selection, Consumer<SearchArgs> options) {
        return $_field("search", new SearchResultCgBuilder(), selection, new SearchArgs(), options);
    }

    public QueryCgBuilder search(SearchResultCgBuilder selection, Consumer<SearchArgs> options) {
        return $_field("search", selection, new SearchArgs(), options);
    }

    /**
     * The shelves of each room
     */
    public QueryCgBuilder shelves(Consumer<ShelfCgBuilder> selection) {
        return $_field("shelves", new ShelfCgBuilder(), selection);
    }

    /**
     * The shelves of each room
     */
    public QueryCgBuilder shelves(ShelfCgBuilder selection) {
        return $_field("shelves", selection);
    }

    /**
     * The shelves of each room
     */
    public QueryCgBuilder shelves(Consumer<ShelfCgBuilder> selection, Consumer<ShelvesArgs> options) {
        return $_field("shelves", new ShelfCgBuilder(), selection, new ShelvesArgs(), options);
    }

    /**
     * The shelves of each room
     */
    public QueryCgBuilder shelves(ShelfCgBuilder selection, Consumer<ShelvesArgs> options) {
        return $_field("shelves", selection, new ShelvesArgs(), options);
    }

    /**
     * Arguments of <code>node</code>. The required ones are always parameters of the method.
     */
    public static class NodeArgs extends CgFieldBuilder<NodeArgs> {

        public NodeArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        public NodeArgs id() {
            return $_arg("id");
        }

        public NodeArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>nodes</code>. The required ones are always parameters of the method.
     */
    public static class NodesArgs extends CgFieldBuilder<NodesArgs> {

        public NodesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("first");
            return this;
        }

        public NodesArgs ids() {
            return $_arg("ids");
        }

        public NodesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        public NodesArgs first() {
            return $_arg("first");
        }

        public NodesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>library</code>. The required ones are always parameters of the method.
     */
    public static class LibraryArgs extends CgFieldBuilder<LibraryArgs> {

        public LibraryArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        public LibraryArgs name() {
            return $_arg("name");
        }

        public LibraryArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>booksSince</code>. The required ones are always parameters of the method.
     */
    public static class BooksSinceArgs extends CgFieldBuilder<BooksSinceArgs> {

        public BooksSinceArgs $_addAllArgs() {
            $_arg("date");
            return this;
        }

        public BooksSinceArgs date() {
            return $_arg("date");
        }

        public BooksSinceArgs date(Consumer<CgArgBuilder> options) {
            return $_arg("date", options);
        }
    }

    /**
     * Arguments of <code>search</code>. The required ones are always parameters of the method.
     */
    public static class SearchArgs extends CgFieldBuilder<SearchArgs> {

        public SearchArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("text");
            return this;
        }

        public SearchArgs filter() {
            return $_arg("filter");
        }

        public SearchArgs filter(Consumer<BookFilterCgBuilder> selection) {
            return $_arg("filter", new BookFilterCgBuilder(), selection);
        }

        public SearchArgs filter(Consumer<BookFilterCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filter", new BookFilterCgBuilder(), selection, options);
        }

        public SearchArgs text() {
            return $_arg("text");
        }

        public SearchArgs text(Consumer<CgArgBuilder> options) {
            return $_arg("text", options);
        }
    }

    /**
     * Arguments of <code>shelves</code>. The required ones are always parameters of the method.
     */
    public static class ShelvesArgs extends CgFieldBuilder<ShelvesArgs> {

        public ShelvesArgs $_addAllArgs() {
            $_arg("positions");
            $_arg("filter");
            return this;
        }

        public ShelvesArgs positions() {
            return $_arg("positions");
        }

        public ShelvesArgs positions(Consumer<CgArgBuilder> options) {
            return $_arg("positions", options);
        }

        public ShelvesArgs filter() {
            return $_arg("filter");
        }

        public ShelvesArgs filter(Consumer<ShelfFilterCgBuilder> selection) {
            return $_arg("filter", new ShelfFilterCgBuilder(), selection);
        }

        public ShelvesArgs filter(Consumer<ShelfFilterCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filter", new ShelfFilterCgBuilder(), selection, options);
        }
    }
}
