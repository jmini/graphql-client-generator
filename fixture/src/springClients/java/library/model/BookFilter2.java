package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BookFilter2 {

    @JsonProperty("since")
    private DateTime since;

    public DateTime getSince() {
        return this.since;
    }

    public BookFilter2 setSince(DateTime since) {
        this.since = since;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.since);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookFilter2 other = (BookFilter2) obj;
        return Objects.equals(this.since, other.since);
    }

    @Override
    public String toString() {
        return "BookFilter2 [since=" + this.since + "]";
    }
}
