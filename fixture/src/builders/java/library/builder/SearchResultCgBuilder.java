package library.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SearchResultCgBuilder extends CgTypeBuilder<SearchResultCgBuilder> {

    public SearchResultCgBuilder() {
        super("SearchResult");
    }

    public SearchResultCgBuilder $_onBook(Consumer<BookCgBuilder> selection) {
        return $_on(new BookCgBuilder(), selection);
    }

    public SearchResultCgBuilder $_onBook(BookCgBuilder selection) {
        return $_on(selection);
    }

    public SearchResultCgBuilder $_onAuthor(Consumer<AuthorCgBuilder> selection) {
        return $_on(new AuthorCgBuilder(), selection);
    }

    public SearchResultCgBuilder $_onAuthor(AuthorCgBuilder selection) {
        return $_on(selection);
    }

    public SearchResultCgBuilder $_onMagazine(Consumer<MagazineCgBuilder> selection) {
        return $_on(new MagazineCgBuilder(), selection);
    }

    public SearchResultCgBuilder $_onMagazine(MagazineCgBuilder selection) {
        return $_on(selection);
    }
}
