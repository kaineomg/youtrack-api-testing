package base;

import io.restassured.RestAssured;
import org.testng.annotations.*;

public class BaseTest  {

    protected static final String TOKEN = "perm-YWRtaW4=.NDMtMg==.dmbKiU65U1Z5IxGZcc6Eo633fQTgTy";
    protected static final String BASE_URL = "http://localhost:8080";

    @BeforeSuite
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }
}