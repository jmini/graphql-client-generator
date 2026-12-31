package library.model;

import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

/**
 * Lists of lists
 */
@Type("Shelf")
public class Shelf implements HasRows {

    private String name;

    private List<List<String>> labels;

    private List<List<DateTime>> openedAt;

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
