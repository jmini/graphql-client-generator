package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BookCgBuilder extends CgTypeBuilder<BookCgBuilder> {

    public BookCgBuilder() {
        super("Book");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BookCgBuilder $_addAllFields() {
        $_field("id");
        $_field("createdAt");
        $_field("title");
        $_field("class");
        $_field("rating");
        $_field("publishedAt");
        return this;
    }

    public BookCgBuilder id() {
        return $_field("id");
    }

    public BookCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookCgBuilder createdAt() {
        return $_field("createdAt");
    }

    public BookCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookCgBuilder title() {
        return $_field("title");
    }

    public BookCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookCgBuilder class_() {
        return $_field("class");
    }

    public BookCgBuilder class_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("class", new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookCgBuilder rating() {
        return $_field("rating");
    }

    public BookCgBuilder rating(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rating", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A DateTime, declared with the wrong type
     */
    public BookCgBuilder publishedAt() {
        return $_field("publishedAt");
    }

    /**
     * A DateTime, declared with the wrong type
     */
    public BookCgBuilder publishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * @deprecated Use title
     */
    @Deprecated
    public BookCgBuilder oldTitle() {
        return $_field("oldTitle");
    }

    /**
     * @deprecated Use title
     */
    @Deprecated
    public BookCgBuilder oldTitle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oldTitle", new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookCgBuilder author(Consumer<AuthorCgBuilder> selection) {
        return $_field("author", new AuthorCgBuilder(), selection);
    }

    public BookCgBuilder author(AuthorCgBuilder selection) {
        return $_field("author", selection);
    }

    public BookCgBuilder author(Consumer<AuthorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new AuthorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookCgBuilder author(AuthorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public BookCgBuilder reviews() {
        return $_field("reviews");
    }

    public BookCgBuilder reviews(Consumer<ReviewsArgs> options) {
        return $_field("reviews", new ReviewsArgs(), options);
    }

    /**
     * Arguments of <code>reviews</code>. The required ones are always parameters of the method.
     */
    public static class ReviewsArgs extends CgFieldBuilder<ReviewsArgs> {

        public ReviewsArgs $_addAllArgs() {
            $_arg("minimum");
            $_arg("language");
            return this;
        }

        public ReviewsArgs minimum() {
            return $_arg("minimum");
        }

        public ReviewsArgs minimum(Consumer<CgArgBuilder> options) {
            return $_arg("minimum", options);
        }

        public ReviewsArgs language() {
            return $_arg("language");
        }

        public ReviewsArgs language(Consumer<CgArgBuilder> options) {
            return $_arg("language", options);
        }
    }
}
