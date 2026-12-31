package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RenameBookInput implements BookChange {

    @JsonProperty("id")
    private String id;

    @JsonProperty("title")
    private String title;

    public String getId() {
        return this.id;
    }

    public RenameBookInput setId(String id) {
        this.id = id;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public RenameBookInput setTitle(String title) {
        this.title = title;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.title);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RenameBookInput other = (RenameBookInput) obj;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.title, other.title);
    }

    @Override
    public String toString() {
        return "RenameBookInput [id=" + this.id + ", title=" + this.title + "]";
    }
}
