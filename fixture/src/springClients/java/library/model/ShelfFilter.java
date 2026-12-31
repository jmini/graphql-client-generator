package library.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ShelfFilter {

    @JsonProperty("labels")
    private List<List<String>> labels;

    @JsonProperty("openedAt")
    private List<List<DateTime>> openedAt;

    public List<List<String>> getLabels() {
        return this.labels;
    }

    public ShelfFilter setLabels(List<List<String>> labels) {
        this.labels = labels;
        return this;
    }

    public List<List<DateTime>> getOpenedAt() {
        return this.openedAt;
    }

    public ShelfFilter setOpenedAt(List<List<DateTime>> openedAt) {
        this.openedAt = openedAt;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.labels, this.openedAt);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShelfFilter other = (ShelfFilter) obj;
        return Objects.equals(this.labels, other.labels)
                && Objects.equals(this.openedAt, other.openedAt);
    }

    @Override
    public String toString() {
        return "ShelfFilter [labels=" + this.labels + ", openedAt=" + this.openedAt + "]";
    }
}
