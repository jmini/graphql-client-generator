package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Library3 implements HasBooks {

    @JsonProperty("books")
    private BookConnection3 books;

    public BookConnection3 getBooks() {
        return this.books;
    }

    public Library3 setBooks(BookConnection3 books) {
        this.books = books;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.books);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Library3 other = (Library3) obj;
        return Objects.equals(this.books, other.books);
    }

    @Override
    public String toString() {
        return "Library3 [books=" + this.books + "]";
    }
}
