package jsonYapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
@Data
public class Squad {
    @JsonProperty("squadName")
    private String squadName;
    @JsonProperty("home_town")
    private String home_town;
    @JsonProperty("formed")
    private int formed;
    @JsonProperty("secretBase")
    private String secretBase;
    @JsonProperty("active")
    private boolean active;
    @JsonProperty("members")
    private List<Superhero> members;

}
