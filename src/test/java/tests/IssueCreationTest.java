package tests;

import dto.CreatedIssue;
import dto.Project;
import org.testng.annotations.Test;
import requests.CreateIssueRequest;
import specifications.request.RequestSpecs;
import specifications.response.ResponseSpecs;
import utils.CsvReader;
import java.util.List;
import java.util.Random;
import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class IssueCreationTest extends BaseTest {

    @Test(description = "Создаёт задачу с рандомным названием из CSV," +
            " назначает её пользователю admin и устанавливает приоритет Show-stopper")
    public void createCorrectIssueTest() {

        String projectId = CleanUpTest.projectIdToDelete;

        List<String> summaries = CsvReader.readNamesFromCsv("data.csv");
        String randomSummary = summaries.get(new Random().nextInt(summaries.size()));

        Project project = Project.buildWithId(projectId);

        CreateIssueRequest.CustomField priorityField =
                CreateIssueRequest.buildPriorityField("Show-stopper");
        CreateIssueRequest.CustomField assigneeField =
                CreateIssueRequest.buildAssigneeField("admin");

        CreateIssueRequest request = CreateIssueRequest.build(
                project,
                randomSummary,
                "Созданая задача с помощью rest assured.",
                List.of(priorityField, assigneeField)
        );

        CreatedIssue createdIssue = given()
                .spec(RequestSpecs.baseAuthSpec(TOKEN))
                .body(request)
                .when()
                .post("/api/issues")
                .then()
                .spec(ResponseSpecs.createIssueSpec())
                .log().ifValidationFails()
                .extract().as(CreatedIssue.class);

        assertThat(createdIssue.getId(), notNullValue());
        assertThat(createdIssue.getType(), equalTo("Issue"));
    }

    @Test(description = "Негативный тест который проверяет что сервер возвращает 400 при " +
            "попытке создать задачу с несуществующим id проекта")
    public void createInvalidIssueTest() {

        Project invalidProject = Project.buildWithId("notCorrectId");

        CreateIssueRequest.CustomField priorityField =
                CreateIssueRequest.buildPriorityField("Show-stopper");
        CreateIssueRequest.CustomField assigneeField =
                CreateIssueRequest.buildAssigneeField("admin");

        CreateIssueRequest request = CreateIssueRequest.build(
                invalidProject,
                "Task with invalid project",
                "This should fail due to invalid project ID.",
                List.of(priorityField, assigneeField)
        );

        given()
                .spec(RequestSpecs.baseAuthSpec(TOKEN))
                .body(request)
                .when()
                .post("/api/issues")
                .then()
                .spec(ResponseSpecs.createInvalidIssueSpec())
                .log().all();
    }
}