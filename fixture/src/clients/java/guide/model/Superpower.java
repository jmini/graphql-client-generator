package guide.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

/**
 * A superpower that a superhero possesses
 */
@Type("Superpower")
public class Superpower implements Ability, Power {

    /**
     * The name of the superpower that a superherow has
     */
    private String name;

    public String getName() {
        return this.name;
    }

    public Superpower setName(String name) {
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
        Superpower other = (Superpower) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public String toString() {
        return "Superpower [name=" + this.name + "]";
    }
}
