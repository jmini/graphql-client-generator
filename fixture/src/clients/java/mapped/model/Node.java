package mapped.model;

import java.time.OffsetDateTime;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Node")
public class Node {

    /**
     * Date &amp; time, &lt;b&gt;UTC&lt;/b&gt;
     */
    private OffsetDateTime createdAt;

    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public Node setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.createdAt);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Node other = (Node) obj;
        return Objects.equals(this.createdAt, other.createdAt);
    }

    @Override
    public String toString() {
        return "Node [createdAt=" + this.createdAt + "]";
    }
}
