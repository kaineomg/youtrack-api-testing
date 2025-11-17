package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Project {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("shortName")
    private String shortName;
    @JsonProperty("description")
    private String description;
    @JsonProperty("leader")
    private Leader leader;
    @JsonProperty("$type")
    private String type;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Leader {
        @JsonProperty("id")
        private String id;
        @JsonProperty("login")
        private String login;
        @JsonProperty("name")
        private String name;
        @JsonProperty("$type")
        private String type;
    }

    public static Project buildWithId(String id) {
        Project project = new Project();
        project.setId(id);
        return project;
    }
}