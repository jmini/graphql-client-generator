package guide.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;

/**
 * City where a superhero is located or operates
 */
@Input("CityInput")
public class CityInput {

    /**
     * The name of the city
     */
    private String name;

    /**
     * A short abbreviation or symbolic representation of the city
     */
    private String symbol;

    public String getName() {
        return this.name;
    }

    public CityInput setName(String name) {
        this.name = name;
        return this;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public CityInput setSymbol(String symbol) {
        this.symbol = symbol;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.symbol);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CityInput other = (CityInput) obj;
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.symbol, other.symbol);
    }

    @Override
    public String toString() {
        return "CityInput [name=" + this.name + ", symbol=" + this.symbol + "]";
    }
}
