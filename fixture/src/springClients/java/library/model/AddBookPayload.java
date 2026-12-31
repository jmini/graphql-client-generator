package library.model;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class AddBookPayload implements Payload, Serializable {

    @JsonProperty("errors")
    private List<String> errors;

    @JsonProperty("book")
    private BookId book;

    public List<String> getErrors() {
        return this.errors;
    }

    public AddBookPayload setErrors(List<String> errors) {
        this.errors = errors;
        return this;
    }

    public BookId getBook() {
        return this.book;
    }

    public AddBookPayload setBook(BookId book) {
        this.book = book;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.errors, this.book);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AddBookPayload other = (AddBookPayload) obj;
        return Objects.equals(this.errors, other.errors)
                && Objects.equals(this.book, other.book);
    }

    @Override
    public String toString() {
        return "AddBookPayload [errors=" + this.errors + ", book=" + this.book + "]";
    }
}
