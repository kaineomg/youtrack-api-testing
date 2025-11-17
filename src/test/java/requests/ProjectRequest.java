package requests;

import lombok.Data;

@Data
public class ProjectRequest {
    private String description;
    private String name;
    private String shortName;
    private Leader leader;

    @Data
    public static class Leader {
        private String id;
    }
    public static ProjectRequest build(
            String description,
            String name,
            String shortName,
            String leaderId) {

        ProjectRequest.Leader leader = new ProjectRequest.Leader();
        leader.setId(leaderId);

        ProjectRequest request = new ProjectRequest();
        request.setDescription(description);
        request.setName(name);
        request.setShortName(shortName);
        request.setLeader(leader);

        return request;
    }
}