package library.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public class DateTime {

    private String value;

    public DateTime(String value) {
        this.value = value;
    }

    @JsonCreator
    public static DateTime valueOf(String value) {
        return new DateTime(value);
    }

    public String getValue() {
        return this.value;
    }

    @Override
    @JsonValue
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
