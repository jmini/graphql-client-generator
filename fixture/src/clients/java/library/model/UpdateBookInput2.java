package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;

import jakarta.json.bind.annotation.JsonbProperty;

@Input("UpdateBookInput")
public class UpdateBookInput2 implements BookChange {

    private String id;

    @JsonbProperty(value = "createdAt", nillable = true)
    private DateTime createdAt;

    private BookDetailsInput2 details;

    public String getId() {
        return this.id;
    }

    public UpdateBookInput2 setId(String id) {
        this.id = id;
        return this;
    }

    public DateTime getCreatedAt() {
        return this.createdAt;
    }

    public UpdateBookInput2 setCreatedAt(DateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public BookDetailsInput2 getDetails() {
        return this.details;
    }

    public UpdateBookInput2 setDetails(BookDetailsInput2 details) {
        this.details = details;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.createdAt, this.details);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateBookInput2 other = (UpdateBookInput2) obj;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.createdAt, other.createdAt)
                && Objects.equals(this.details, other.details);
    }

    @Override
    public String toString() {
        return "UpdateBookInput2 [id=" + this.id + ", createdAt=" + this.createdAt + ", details=" + this.details + "]";
    }
}
