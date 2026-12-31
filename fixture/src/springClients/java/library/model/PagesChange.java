package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PagesChange implements DetailsChange {

    @JsonProperty("pages")
    @JsonInclude(JsonInclude.Include.ALWAYS)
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
