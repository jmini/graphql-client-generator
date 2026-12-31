package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Name;
import org.eclipse.microprofile.graphql.Type;

import io.smallrye.graphql.api.Union;
import jakarta.json.bind.annotation.JsonbSubtype;
import jakarta.json.bind.annotation.JsonbTypeInfo;

@Union
@Name("SearchResult")
@JsonbTypeInfo(key = "__typename", value = {
        @JsonbSubtype(alias = "Author", type = Author.class),
        @JsonbSubtype(alias = "Book", type = BookTitle.class),
        @JsonbSubtype(alias = "Magazine", type = SearchResult.Magazine.class)
})
public interface SearchResult {

    @Type("Magazine")
    class Magazine implements SearchResult {

        @Name("__typename")
        private String typename;

        public String getTypename() {
            return this.typename;
        }

        public Magazine setTypename(String typename) {
            this.typename = typename;
            return this;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.typename);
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
            return Objects.equals(this.typename, other.typename);
        }

        @Override
        public String toString() {
            return "Magazine [typename=" + this.typename + "]";
        }
    }
}
