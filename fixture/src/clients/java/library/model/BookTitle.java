package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Book")
public class BookTitle implements SearchResult {

    private String title;

    public String getTitle() {
        return this.title;
    }

    public BookTitle setTitle(String title) {
        this.title = title;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.title);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookTitle other = (BookTitle) obj;
        return Objects.equals(this.title, other.title);
    }

    @Override
    public String toString() {
        return "BookTitle [title=" + this.title + "]";
    }
}
