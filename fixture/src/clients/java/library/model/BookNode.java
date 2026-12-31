package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Book")
public class BookNode implements Node {

    private String id;

    private DateTime createdAt;

    private String title;

    public String getId() {
        return this.id;
    }

    public BookNode setId(String id) {
        this.id = id;
        return this;
    }

    public DateTime getCreatedAt() {
        return this.createdAt;
    }

    public BookNode setCreatedAt(DateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public BookNode setTitle(String title) {
        this.title = title;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.createdAt, this.title);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookNode other = (BookNode) obj;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.createdAt, other.createdAt)
                && Objects.equals(this.title, other.title);
    }

    @Override
    public String toString() {
        return "BookNode [id=" + this.id + ", createdAt=" + this.createdAt + ", title=" + this.title + "]";
    }
}
