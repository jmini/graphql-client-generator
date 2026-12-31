package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class NodeId {

    @JsonProperty("id")
    private String id;

    public String getId() {
        return this.id;
    }

    public NodeId setId(String id) {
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
        NodeId other = (NodeId) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "NodeId [id=" + this.id + "]";
    }
}
