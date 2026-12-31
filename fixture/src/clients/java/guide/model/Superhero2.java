package guide.model;

import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Type;

/**
 * Representation of a Superhero
 */
@Type("Superhero")
public class Superhero2 {

    /**
     * The name of the superhero
     */
    private String name;

    /**
     * A list of abilities the superhero possesses, which can be superpowers or general attributes
     */
    @Name("abilities")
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
