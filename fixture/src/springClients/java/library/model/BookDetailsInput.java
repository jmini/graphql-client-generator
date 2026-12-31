package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BookDetailsInput {

    @JsonProperty("language")
    private String language;

    @JsonProperty("pages")
    private Integer pages;

    @JsonProperty("sequel")
    private UpdateBookInput sequel;

    public String getLanguage() {
        return this.language;
    }

    public BookDetailsInput setLanguage(String language) {
        this.language = language;
        return this;
    }

    public Integer getPages() {
        return this.pages;
    }

    public BookDetailsInput setPages(Integer pages) {
        this.pages = pages;
        return this;
    }

    public UpdateBookInput getSequel() {
        return this.sequel;
    }

    public BookDetailsInput setSequel(UpdateBookInput sequel) {
        this.sequel = sequel;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.language, this.pages, this.sequel);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BookDetailsInput other = (BookDetailsInput) obj;
        return Objects.equals(this.language, other.language)
                && Objects.equals(this.pages, other.pages)
                && Objects.equals(this.sequel, other.sequel);
    }

    @Override
    public String toString() {
        return "BookDetailsInput [language=" + this.language + ", pages=" + this.pages + ", sequel=" + this.sequel + "]";
    }
}
