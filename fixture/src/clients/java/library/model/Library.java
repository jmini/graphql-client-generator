package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Library")
public class Library {

    private String name;

    private BookConnection books;

    public String getName() {
        return this.name;
    }

    public Library setName(String name) {
        this.name = name;
        return this;
    }

    public BookConnection getBooks() {
        return this.books;
    }

    public Library setBooks(BookConnection books) {
        this.books = books;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.books);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Library other = (Library) obj;
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.books, other.books);
    }

    @Override
    public String toString() {
        return "Library [name=" + this.name + ", books=" + this.books + "]";
    }
}
