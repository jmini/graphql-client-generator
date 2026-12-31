package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Interface;
import org.eclipse.microprofile.graphql.Type;

import jakarta.json.bind.annotation.JsonbSubtype;
import jakarta.json.bind.annotation.JsonbTypeInfo;

@Interface
@JsonbTypeInfo(key = "__typename", value = {
        @JsonbSubtype(alias = "Author", type = Node.Author.class),
        @JsonbSubtype(alias = "Book", type = BookNode.class),
        @JsonbSubtype(alias = "Magazine", type = Node.Magazine.class)
})
public interface Node {

    String getId();

    /**
     * Date &amp; time, &lt;b&gt;UTC&lt;/b&gt;
     */
    DateTime getCreatedAt();

    @Type("Author")
    class Author implements Node {

        private String id;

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

    @Type("Magazine")
    class Magazine implements Node {

        private String id;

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
