package guide.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * An ability that a superhero possesses, which can be either a superpower or a general attribute
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "__typename")
@JsonSubTypes({
        @JsonSubTypes.Type(name = "Attribute", value = Attribute.class),
        @JsonSubTypes.Type(name = "Superpower", value = Superpower.class)
})
public interface Ability {
}
