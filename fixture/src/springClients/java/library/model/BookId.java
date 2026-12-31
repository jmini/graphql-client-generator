package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class BookId {

    @JsonProperty("id")
    private String id;

    public String getId() {
        return this.id;
    }

    public BookId setId(String id) {
        this.id = id;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookId other = (BookId) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "BookId [id=" + this.id + "]";
    }
}
