package countries.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Language")
public class Language {

    private String name;

    public String getName() {
        return this.name;
    }

    public Language setName(String name) {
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
        Language other = (Language) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public String toString() {
        return "Language [name=" + this.name + "]";
    }
}
