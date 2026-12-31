package guide.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * A general attribute that a superhero possesses
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public class Attribute implements Ability {

    /**
     * Attribute name (e.g. intelligence, strength, speed ...) that describes a superhero
     */
    @JsonProperty("name")
    private String name;

    /**
     * Value from 0-100 indicating their rating for that particular attribute
     */
    @JsonProperty("rating")
    private Integer rating;

    public String getName() {
        return this.name;
    }

    public Attribute setName(String name) {
        this.name = name;
        return this;
    }

    public Integer getRating() {
        return this.rating;
    }

    public Attribute setRating(Integer rating) {
        this.rating = rating;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.rating);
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
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.rating, other.rating);
    }

    @Override
    public String toString() {
        return "Attribute [name=" + this.name + ", rating=" + this.rating + "]";
    }
}
