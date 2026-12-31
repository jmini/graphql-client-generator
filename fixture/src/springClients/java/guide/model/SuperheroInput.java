package guide.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Representation of a Superhero
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SuperheroInput {

    /**
     * The city where the superhero is based or operates
     */
    @JsonProperty("city")
    private CityInput city;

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

    public CityInput getCity() {
        return this.city;
    }

    public SuperheroInput setCity(CityInput city) {
        this.city = city;
        return this;
    }

    public Gender getGender() {
        return this.gender;
    }

    public SuperheroInput setGender(Gender gender) {
        this.gender = gender;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public SuperheroInput setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.city, this.gender, this.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SuperheroInput other = (SuperheroInput) obj;
        return Objects.equals(this.city, other.city)
                && Objects.equals(this.gender, other.gender)
                && Objects.equals(this.name, other.name);
    }

    @Override
    public String toString() {
        return "SuperheroInput [city=" + this.city + ", gender=" + this.gender + ", name=" + this.name + "]";
    }
}
