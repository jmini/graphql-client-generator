package library.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Lists of lists
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Shelf implements HasRows {

    @JsonProperty("name")
    private String name;

    @JsonProperty("labels")
    private List<List<String>> labels;

    @JsonProperty("openedAt")
    private List<List<DateTime>> openedAt;

    @JsonProperty("rows")
    private List<List<Book4>> rows;

    public String getName() {
        return this.name;
    }

    public Shelf setName(String name) {
        this.name = name;
        return this;
    }

    public List<List<String>> getLabels() {
        return this.labels;
    }

    public Shelf setLabels(List<List<String>> labels) {
        this.labels = labels;
        return this;
    }

    public List<List<DateTime>> getOpenedAt() {
        return this.openedAt;
    }

    public Shelf setOpenedAt(List<List<DateTime>> openedAt) {
        this.openedAt = openedAt;
        return this;
    }

    public List<List<Book4>> getRows() {
        return this.rows;
    }

    public Shelf setRows(List<List<Book4>> rows) {
        this.rows = rows;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.labels, this.openedAt, this.rows);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Shelf other = (Shelf) obj;
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.labels, other.labels)
                && Objects.equals(this.openedAt, other.openedAt)
                && Objects.equals(this.rows, other.rows);
    }

    @Override
    public String toString() {
        return "Shelf [name=" + this.name + ", labels=" + this.labels + ", openedAt=" + this.openedAt + ", rows=" + this.rows + "]";
    }
}
