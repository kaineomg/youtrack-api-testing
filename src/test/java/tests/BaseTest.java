package tests;

import io.restassured.RestAssured;
import org.testng.annotations.*;
import specifications.request.RequestSpecs;

public class BaseTest  {

    protected static final String TOKEN = "perm-YWRtaW4=.NDMtMg==.dmbKiU65U1Z5IxGZcc6Eo633fQTgTy";
    protected static final String BASE_URL = "http://localhost:8080";

    @BeforeSuite
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @AfterSuite(description = "Очистка после всех тестов")
    public void deleteProjectAfterAllTests() {
        RestAssured.baseURI = "http://localhost:8080";

        RestAssured
                .given()
                .spec(RequestSpecs.baseAuthSpec(BaseTest.TOKEN))
                .when()
                .delete("/api/admin/projects/" + CleanUpTest.projectIdToDelete)
                .then()
                .statusCode(200)
                .log().all();
    }

}