package countries.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Continent")
public class Continent {

    private String code;

    private String name;

    public String getCode() {
        return this.code;
    }

    public Continent setCode(String code) {
        this.code = code;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Continent setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.code, this.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Continent other = (Continent) obj;
        return Objects.equals(this.code, other.code)
                && Objects.equals(this.name, other.name);
    }

    @Override
    public String toString() {
        return "Continent [code=" + this.code + ", name=" + this.name + "]";
    }
}
