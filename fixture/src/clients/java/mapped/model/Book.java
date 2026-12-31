package mapped.model;

import java.time.OffsetDateTime;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Book")
public class Book implements SearchResult {

    private OffsetDateTime createdAt;

    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public Book setCreatedAt(OffsetDateTime createdAt) {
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
        Book other = (Book) obj;
        return Objects.equals(this.createdAt, other.createdAt);
    }

    @Override
    public String toString() {
        return "Book [createdAt=" + this.createdAt + "]";
    }
}
