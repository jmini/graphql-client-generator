package library.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class BookConnection {

    /**
     * The next page
     */
    @JsonProperty("endCursor")
    private String endCursor;

    @JsonProperty("nodes")
    private List<Book> nodes;

    public String getEndCursor() {
        return this.endCursor;
    }

    public BookConnection setEndCursor(String endCursor) {
        this.endCursor = endCursor;
        return this;
    }

    public List<Book> getNodes() {
        return this.nodes;
    }

    public BookConnection setNodes(List<Book> nodes) {
        this.nodes = nodes;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.endCursor, this.nodes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookConnection other = (BookConnection) obj;
        return Objects.equals(this.endCursor, other.endCursor)
                && Objects.equals(this.nodes, other.nodes);
    }

    @Override
    public String toString() {
        return "BookConnection [endCursor=" + this.endCursor + ", nodes=" + this.nodes + "]";
    }
}
