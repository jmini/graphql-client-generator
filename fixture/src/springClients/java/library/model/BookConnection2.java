package library.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class BookConnection2 implements Books {

    @JsonProperty("nodes")
    private List<Book2> nodes;

    public List<Book2> getNodes() {
        return this.nodes;
    }

    public BookConnection2 setNodes(List<Book2> nodes) {
        this.nodes = nodes;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nodes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookConnection2 other = (BookConnection2) obj;
        return Objects.equals(this.nodes, other.nodes);
    }

    @Override
    public String toString() {
        return "BookConnection2 [nodes=" + this.nodes + "]";
    }
}
