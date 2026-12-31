package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;

@Input("BookDetailsInput")
public class LanguageChange implements DetailsChange {

    private String language;

    public String getLanguage() {
        return this.language;
    }

    public LanguageChange setLanguage(String language) {
        this.language = language;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.language);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LanguageChange other = (LanguageChange) obj;
        return Objects.equals(this.language, other.language);
    }

    @Override
    public String toString() {
        return "LanguageChange [language=" + this.language + "]";
    }
}
