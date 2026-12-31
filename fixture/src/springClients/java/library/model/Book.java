package library.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Book {

    @JsonProperty("title")
    private String title;

    @JsonProperty("class")
    private BookClass _class;

    @JsonProperty("rating")
    private Double rating;

    @JsonProperty("author")
    private Author author;

    @JsonProperty("reviews")
    private List<String> reviews;

    @JsonProperty("frenchReviews")
    private List<String> frenchReviews;

    public String getTitle() {
        return this.title;
    }

    public Book setTitle(String title) {
        this.title = title;
        return this;
    }

    public BookClass get_class() {
        return this._class;
    }

    public Book set_class(BookClass _class) {
        this._class = _class;
        return this;
    }

    public Double getRating() {
        return this.rating;
    }

    public Book setRating(Double rating) {
        this.rating = rating;
        return this;
    }

    public Author getAuthor() {
        return this.author;
    }

    public Book setAuthor(Author author) {
        this.author = author;
        return this;
    }

    public List<String> getReviews() {
        return this.reviews;
    }

    public Book setReviews(List<String> reviews) {
        this.reviews = reviews;
        return this;
    }

    public List<String> getFrenchReviews() {
        return this.frenchReviews;
    }

    public Book setFrenchReviews(List<String> frenchReviews) {
        this.frenchReviews = frenchReviews;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.title, this._class, this.rating, this.author, this.reviews, this.frenchReviews);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Book other = (Book) obj;
        return Objects.equals(this.title, other.title)
                && Objects.equals(this._class, other._class)
                && Objects.equals(this.rating, other.rating)
                && Objects.equals(this.author, other.author)
                && Objects.equals(this.reviews, other.reviews)
                && Objects.equals(this.frenchReviews, other.frenchReviews);
    }

    @Override
    public String toString() {
        return "Book [title=" + this.title + ", _class=" + this._class + ", rating=" + this.rating + ", author=" + this.author + ", reviews=" + this.reviews + ", frenchReviews=" + this.frenchReviews + "]";
    }
}
