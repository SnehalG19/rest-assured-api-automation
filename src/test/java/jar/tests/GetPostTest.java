package jar.tests;

import org.junit.jupiter.api.Test;

import jar.BaseTest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetPostTest extends BaseTest {

    @Test
    public void getPostTest() {

        given()
            .spec(requestSpec)
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", notNullValue());
    }
}