package guide.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Type;

import io.smallrye.graphql.api.Union;
import jakarta.json.bind.annotation.JsonbSubtype;
import jakarta.json.bind.annotation.JsonbTypeInfo;

/**
 * An ability that a superhero possesses, which can be either a superpower or a general attribute
 */
@Union
@Name("Ability")
@JsonbTypeInfo(key = "__typename", value = {
        @JsonbSubtype(alias = "Attribute", type = Power.Attribute.class),
        @JsonbSubtype(alias = "Superpower", type = Superpower.class)
})
public interface Power {

    /**
     * A general attribute that a superhero possesses
     */
    @Type("Attribute")
    class Attribute implements Power {

        @Name("__typename")
        private String typename;

        public String getTypename() {
            return this.typename;
        }

        public Attribute setTypename(String typename) {
            this.typename = typename;
            return this;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.typename);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Attribute other = (Attribute) obj;
            return Objects.equals(this.typename, other.typename);
        }

        @Override
        public String toString() {
            return "Attribute [typename=" + this.typename + "]";
        }
    }
}
