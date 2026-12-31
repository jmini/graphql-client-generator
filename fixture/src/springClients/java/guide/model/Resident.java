package guide.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Representation of a Superhero
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Resident {

    /**
     * The name of the superhero
     */
    @JsonProperty("name")
    private String name;

    public String getName() {
        return this.name;
    }

    public Resident setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Resident other = (Resident) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public String toString() {
        return "Resident [name=" + this.name + "]";
    }
}
