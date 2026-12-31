package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "__typename")
@JsonSubTypes({
        @JsonSubTypes.Type(name = "Author", value = Node.Author.class),
        @JsonSubTypes.Type(name = "Book", value = BookNode.class),
        @JsonSubTypes.Type(name = "Magazine", value = Node.Magazine.class)
})
public interface Node {

    String getId();

    /**
     * Date &amp; time, &lt;b&gt;UTC&lt;/b&gt;
     */
    DateTime getCreatedAt();

    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
    @JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
    class Author implements Node {

        @JsonProperty("id")
        private String id;

        @JsonProperty("createdAt")
        private DateTime createdAt;

        public String getId() {
            return this.id;
        }

        public Author setId(String id) {
            this.id = id;
            return this;
        }

        public DateTime getCreatedAt() {
            return this.createdAt;
        }

        public Author setCreatedAt(DateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.id, this.createdAt);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Author other = (Author) obj;
            return Objects.equals(this.id, other.id)
                    && Objects.equals(this.createdAt, other.createdAt);
        }

        @Override
        public String toString() {
            return "Author [id=" + this.id + ", createdAt=" + this.createdAt + "]";
        }
    }

    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
    @JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
    class Magazine implements Node {

        @JsonProperty("id")
        private String id;

        @JsonProperty("createdAt")
        private DateTime createdAt;

        public String getId() {
            return this.id;
        }

        public Magazine setId(String id) {
            this.id = id;
            return this;
        }

        public DateTime getCreatedAt() {
            return this.createdAt;
        }

        public Magazine setCreatedAt(DateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.id, this.createdAt);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Magazine other = (Magazine) obj;
            return Objects.equals(this.id, other.id)
                    && Objects.equals(this.createdAt, other.createdAt);
        }

        @Override
        public String toString() {
            return "Magazine [id=" + this.id + ", createdAt=" + this.createdAt + "]";
        }
    }
}
