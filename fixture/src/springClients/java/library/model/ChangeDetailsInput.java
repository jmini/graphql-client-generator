package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeDetailsInput {

    @JsonProperty("id")
    private String id;

    @JsonProperty("details")
    private DetailsChange details;

    public String getId() {
        return this.id;
    }

    public ChangeDetailsInput setId(String id) {
        this.id = id;
        return this;
    }

    public DetailsChange getDetails() {
        return this.details;
    }

    public ChangeDetailsInput setDetails(DetailsChange details) {
        this.details = details;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.details);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChangeDetailsInput other = (ChangeDetailsInput) obj;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.details, other.details);
    }

    @Override
    public String toString() {
        return "ChangeDetailsInput [id=" + this.id + ", details=" + this.details + "]";
    }
}
