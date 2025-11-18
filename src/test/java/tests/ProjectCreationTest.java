package tests;

import dto.Project;
import org.testng.annotations.*;
import requests.ProjectRequest;
import specifications.request.RequestSpecs;
import specifications.response.ResponseSpecs;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ProjectCreationTest extends BaseTest {

    @Test(description = "Создаёт корректный проект")
    public void createCorrectProjectTest() {

        ProjectRequest request = ProjectRequest.build(
                "A new project created from rest api",
                "Test Project from API",
                "TPA" + System.currentTimeMillis(),
                "2-1");

        Project createdProject = given()
                .spec(RequestSpecs.baseAuthSpec(TOKEN))
                .queryParam("fields", "id,shortName,name,leader(id,login,name)")
                .body(request)
                .when()
                .post("/api/admin/projects")
                .then()
                .spec(ResponseSpecs.createProjectSpec())
                .log().all()
                .extract().as(Project.class);

        CleanUpTest.projectIdToDelete = createdProject.getId();

        assertThat(createdProject.getId(), notNullValue());
        assertThat(createdProject.getName(), equalTo("Test Project from API"));
        assertThat(createdProject.getLeader().getId(), equalTo("2-1"));

    }

    @Test(description = "Негативный тест который проверяет что сервер возвращает" +
            " 400 при попытке создать проект с несуществующим leader.id")
    public void createInvalidProjectTest() {
        ProjectRequest request = ProjectRequest.build(
                "A new project created from rest api",
                "Test Project from API",
                "TPA" + System.currentTimeMillis(),
                "notCorrectId");

        given()
                .spec(RequestSpecs.baseAuthSpec(TOKEN))
                .queryParam("fields", "id,shortName,name,leader(id,login,name)")
                .body(request)
                .when()
                .post("/api/admin/projects")
                .then()
                .spec(ResponseSpecs.createInvalidProjectSpec())
                .log().all()

                .body("error", notNullValue())
                .body("error_description", notNullValue());
    }
}