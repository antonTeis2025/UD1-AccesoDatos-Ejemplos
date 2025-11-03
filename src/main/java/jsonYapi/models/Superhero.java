package jsonYapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
@Data
public class Superhero {
    @JsonProperty("name")
    private String name;
    @JsonProperty("age")
    private int age;
    @JsonProperty("secretIdentity")
    private String secretIdentity;
    @JsonProperty("powers")
    private List<String> powers;


}
