package library.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Name;

@Name("DateTime")
public class DateTime {

    private String value;

    public DateTime(String value) {
        this.value = value;
    }

    public static DateTime valueOf(String value) {
        return new DateTime(value);
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return this.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DateTime other = (DateTime) obj;
        return Objects.equals(this.value, other.value);
    }
}
