package requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import dto.Project;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class CreateIssueRequest {
    private Project project;
    private String summary;
    private String description;
    private List<CustomField> customFields;

    @Data
    public static class CustomField {
        private String name;
        @JsonProperty("$type")
        private String type;
        private Object value;
    }

    public static CustomField buildPriorityField(String value) {
        CustomField field = new CustomField();
        field.setName("Priority");
        field.setType("SingleEnumIssueCustomField");
        field.setValue(Map.of("name", value));
        return field;
    }

    public static CustomField buildAssigneeField(String login) {
        CustomField field = new CustomField();
        field.setName("Assignee");
        field.setType("SingleUserIssueCustomField");
        field.setValue(Map.of("login", login));
        return field;
    }

    public static CreateIssueRequest build(
            Project project,
            String summary,
            String description,
            List<CustomField> fields) {

        CreateIssueRequest request = new CreateIssueRequest();
        request.setProject(project);
        request.setSummary(summary);
        request.setDescription(description);
        request.setCustomFields(fields);
        return request;
    }
}