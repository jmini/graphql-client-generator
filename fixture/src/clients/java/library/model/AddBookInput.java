package library.model;

import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;

@Input("AddBookInput")
public class AddBookInput {

    private String title;

    private String authorId;

    private List<String> tags;

    public String getTitle() {
        return this.title;
    }

    public AddBookInput setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getAuthorId() {
        return this.authorId;
    }

    public AddBookInput setAuthorId(String authorId) {
        this.authorId = authorId;
        return this;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public AddBookInput setTags(List<String> tags) {
        this.tags = tags;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.title, this.authorId, this.tags);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AddBookInput other = (AddBookInput) obj;
        return Objects.equals(this.title, other.title)
                && Objects.equals(this.authorId, other.authorId)
                && Objects.equals(this.tags, other.tags);
    }

    @Override
    public String toString() {
        return "AddBookInput [title=" + this.title + ", authorId=" + this.authorId + ", tags=" + this.tags + "]";
    }
}
