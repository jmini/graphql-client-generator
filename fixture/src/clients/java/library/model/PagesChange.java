package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;

import jakarta.json.bind.annotation.JsonbProperty;

@Input("BookDetailsInput")
public class PagesChange implements DetailsChange {

    @JsonbProperty(value = "pages", nillable = true)
    private Integer pages;

    public Integer getPages() {
        return this.pages;
    }

    public PagesChange setPages(Integer pages) {
        this.pages = pages;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.pages);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PagesChange other = (PagesChange) obj;
        return Objects.equals(this.pages, other.pages);
    }

    @Override
    public String toString() {
        return "PagesChange [pages=" + this.pages + "]";
    }
}
