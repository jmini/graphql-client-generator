package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Library2 implements HasBooks {

    @JsonProperty("name")
    private String name;

    @JsonProperty("books")
    private BookConnection2 books;

    public String getName() {
        return this.name;
    }

    public Library2 setName(String name) {
        this.name = name;
        return this;
    }

    public BookConnection2 getBooks() {
        return this.books;
    }

    public Library2 setBooks(BookConnection2 books) {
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
        Library2 other = (Library2) obj;
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.books, other.books);
    }

    @Override
    public String toString() {
        return "Library2 [name=" + this.name + ", books=" + this.books + "]";
    }
}
