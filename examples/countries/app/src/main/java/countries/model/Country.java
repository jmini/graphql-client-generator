package countries.model;

import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Country")
public class Country {

    private String name;

    private String capital;

    private Continent continent;

    private List<Language> languages;

    public String getName() {
        return this.name;
    }

    public Country setName(String name) {
        this.name = name;
        return this;
    }

    public String getCapital() {
        return this.capital;
    }

    public Country setCapital(String capital) {
        this.capital = capital;
        return this;
    }

    public Continent getContinent() {
        return this.continent;
    }

    public Country setContinent(Continent continent) {
        this.continent = continent;
        return this;
    }

    public List<Language> getLanguages() {
        return this.languages;
    }

    public Country setLanguages(List<Language> languages) {
        this.languages = languages;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.capital, this.continent, this.languages);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Country other = (Country) obj;
        return Objects.equals(this.name, other.name)
                && Objects.equals(this.capital, other.capital)
                && Objects.equals(this.continent, other.continent)
                && Objects.equals(this.languages, other.languages);
    }

    @Override
    public String toString() {
        return "Country [name=" + this.name + ", capital=" + this.capital + ", continent=" + this.continent + ", languages=" + this.languages + "]";
    }
}
