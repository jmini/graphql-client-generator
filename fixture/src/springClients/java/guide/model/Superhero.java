package guide.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Representation of a Superhero
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Superhero {

    /**
     * The gender of the superhero
     */
    @JsonProperty("gender")
    private Gender gender;

    /**
     * The name of the superhero
     */
    @JsonProperty("name")
    private String name;

    /**
     * The city where the superhero is based or operates
     */
    @JsonProperty("city")
    private SimpleCity city;

    /**
     * A list of abilities the superhero possesses, which can be superpowers or general attributes
     */
    @JsonProperty("abilities")
    private List<Ability> abilities;

    public Gender getGender() {
        return this.gender;
    }

    public Superhero setGender(Gender gender) {
        this.gender = gender;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Superhero setName(String name) {
        this.name = name;
        return this;
    }

    public SimpleCity getCity() {
        return this.city;
    }

    public Superhero setCity(SimpleCity city) {
        this.city = city;
        return this;
    }

    public List<Ability> getAbilities() {
        return this.abilities;
    }

    public Superhero setAbilities(List<Ability> abilities) {
        this.abilities = abilities;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.gender, this.name, this.city, this.abilities);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Superhero other = (Superhero) obj;
        return Objects.equals(this.gender, other.gender)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.city, other.city)
                && Objects.equals(this.abilities, other.abilities);
    }

    @Override
    public String toString() {
        return "Superhero [gender=" + this.gender + ", name=" + this.name + ", city=" + this.city + ", abilities=" + this.abilities + "]";
    }
}
