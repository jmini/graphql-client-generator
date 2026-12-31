package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Input;

@Input("BookDetailsInput")
public class BookDetailsInput2 {

    private Integer pages;

    public Integer getPages() {
        return this.pages;
    }

    public BookDetailsInput2 setPages(Integer pages) {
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
        BookDetailsInput2 other = (BookDetailsInput2) obj;
        return Objects.equals(this.pages, other.pages);
    }

    @Override
    public String toString() {
        return "BookDetailsInput2 [pages=" + this.pages + "]";
    }
}
