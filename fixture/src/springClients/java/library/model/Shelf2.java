package library.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Lists of lists
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Shelf2 implements HasRows {

    @JsonProperty("rows")
    private List<List<Book3>> rows;

    public List<List<Book3>> getRows() {
        return this.rows;
    }

    public Shelf2 setRows(List<List<Book3>> rows) {
        this.rows = rows;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.rows);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Shelf2 other = (Shelf2) obj;
        return Objects.equals(this.rows, other.rows);
    }

    @Override
    public String toString() {
        return "Shelf2 [rows=" + this.rows + "]";
    }
}
