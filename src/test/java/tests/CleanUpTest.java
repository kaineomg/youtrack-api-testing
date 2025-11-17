package tests;

import base.BaseTest;
import io.restassured.RestAssured;
import org.testng.annotations.AfterSuite;
import specifications.RequestSpecs;

public class CleanUpTest extends BaseTest {

    public static String projectIdToDelete;

    @AfterSuite(description = "Очистка после всех тестов")
    public void deleteProjectAfterAllTests() {
            RestAssured.baseURI = "http://localhost:8080";

            RestAssured
                    .given()
                    .spec(RequestSpecs.baseAuthSpec(BaseTest.TOKEN))
                    .when()
                    .delete("/api/admin/projects/" + projectIdToDelete)
                    .then()
                    .statusCode(200)
                    .log().all();
        }
    }