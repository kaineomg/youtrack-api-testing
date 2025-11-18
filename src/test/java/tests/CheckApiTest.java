package tests;

import org.testng.annotations.Test;
import specifications.request.RequestSpecs;
import specifications.response.ResponseSpecs;

import static io.restassured.RestAssured.given;

public class CheckApiTest extends BaseTest {

    @Test(priority = 2, description = "Тест для проверки работы API - получает пользователей")
    public void checkApiTest() {
        given()
                .spec(RequestSpecs.baseAuthSpec(TOKEN))
                .when()
                .get("/hub/api/rest/users")
                .then()
                .spec(ResponseSpecs.apiTestSpec())
                .log().all();
    }
}