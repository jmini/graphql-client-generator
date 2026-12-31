package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
public class Book2 implements TitledBook {

    @JsonProperty("title")
    private String title;

    /**
     * A DateTime, declared with the wrong type
     */
    @JsonProperty("publishedAt")
    private DateTime publishedAt;

    public String getTitle() {
        return this.title;
    }

    public Book2 setTitle(String title) {
        this.title = title;
        return this;
    }

    public DateTime getPublishedAt() {
        return this.publishedAt;
    }

    public Book2 setPublishedAt(DateTime publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.title, this.publishedAt);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Book2 other = (Book2) obj;
        return Objects.equals(this.title, other.title)
                && Objects.equals(this.publishedAt, other.publishedAt);
    }

    @Override
    public String toString() {
        return "Book2 [title=" + this.title + ", publishedAt=" + this.publishedAt + "]";
    }
}
