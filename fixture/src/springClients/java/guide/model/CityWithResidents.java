package guide.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * City where a superhero is located or operates
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class CityWithResidents implements City {

    /**
     * The name of the city
     */
    @JsonProperty("name")
    private String name;

    /**
     * A short abbreviation or symbolic representation of the city
     */
    @JsonProperty("symbol")
    private String symbol;

    @JsonProperty("superheroes")
    private List<Resident> superheroes;

    public String getName() {
        return this.name;
    }

    public CityWithResidents setName(String name) {
        this.name = name;
        return this;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public CityWithResidents setSymbol(String symbol) {
        this.symbol = symbol;
        return this;
    }

    public List<Resident> getSuperheroes() {
        return this.superheroes;
    }

    public CityWithResidents setSuperheroes(List<Resident> superheroes) {
        this.superheroes = superheroes;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.symbol, this.superheroes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CityWithResidents other = (CityWithResidents) obj;
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.symbol, other.symbol)
                && Objects.equals(this.superheroes, other.superheroes);
    }

    @Override
    public String toString() {
        return "CityWithResidents [name=" + this.name + ", symbol=" + this.symbol + ", superheroes=" + this.superheroes + "]";
    }
}
