package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;

@Input("UpdateBookInput")
public class UpdateBookInput {

    private String id;

    private String title;

    private DateTime createdAt;

    private BookDetailsInput details;

    public String getId() {
        return this.id;
    }

    public UpdateBookInput setId(String id) {
        this.id = id;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public UpdateBookInput setTitle(String title) {
        this.title = title;
        return this;
    }

    public DateTime getCreatedAt() {
        return this.createdAt;
    }

    public UpdateBookInput setCreatedAt(DateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public BookDetailsInput getDetails() {
        return this.details;
    }

    public UpdateBookInput setDetails(BookDetailsInput details) {
        this.details = details;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.title, this.createdAt, this.details);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateBookInput other = (UpdateBookInput) obj;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.title, other.title)
                && Objects.equals(this.createdAt, other.createdAt)
                && Objects.equals(this.details, other.details);
    }

    @Override
    public String toString() {
        return "UpdateBookInput [id=" + this.id + ", title=" + this.title + ", createdAt=" + this.createdAt + ", details=" + this.details + "]";
    }
}
