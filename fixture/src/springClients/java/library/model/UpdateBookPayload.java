package library.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class UpdateBookPayload implements Payload {

    @JsonProperty("errors")
    private List<String> errors;

    public List<String> getErrors() {
        return this.errors;
    }

    public UpdateBookPayload setErrors(List<String> errors) {
        this.errors = errors;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.errors);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpdateBookPayload other = (UpdateBookPayload) obj;
        return Objects.equals(this.errors, other.errors);
    }

    @Override
    public String toString() {
        return "UpdateBookPayload [errors=" + this.errors + "]";
    }
}
