package guide.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

/**
 * Representation of a Superhero
 */
@Type("Superhero")
public class Resident {

    /**
     * The name of the superhero
     */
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
