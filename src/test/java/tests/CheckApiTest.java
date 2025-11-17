package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import specifications.RequestSpecs;
import static io.restassured.RestAssured.given;

public class CheckApiTest extends BaseTest {

    @Test(priority = 2, description = "Тест для проверки работы API - получает пользователей")
    public void checkApiTest() {
        given()
                .spec(RequestSpecs.baseAuthSpec(TOKEN))
                .when()
                .get("/hub/api/rest/users")
                .then()
                .statusCode(200)
                .log().all();
    }
}