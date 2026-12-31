package guide.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Representation of a Superhero
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Superhero2 {

    /**
     * The name of the superhero
     */
    @JsonProperty("name")
    private String name;

    /**
     * A list of abilities the superhero possesses, which can be superpowers or general attributes
     */
    @JsonProperty("powers")
    private List<Power> powers;

    public String getName() {
        return this.name;
    }

    public Superhero2 setName(String name) {
        this.name = name;
        return this;
    }

    public List<Power> getPowers() {
        return this.powers;
    }

    public Superhero2 setPowers(List<Power> powers) {
        this.powers = powers;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.powers);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Superhero2 other = (Superhero2) obj;
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.powers, other.powers);
    }

    @Override
    public String toString() {
        return "Superhero2 [name=" + this.name + ", powers=" + this.powers + "]";
    }
}
