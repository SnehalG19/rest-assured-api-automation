package jar.tests;

import java.util.Map;

import org.junit.jupiter.api.Test;

import jar.BaseTest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UpdatePostTest extends BaseTest {

    @Test
    public void updatePostTest() {

        Map<String, Object> requestBody = Map.of(
            "id", 1,
            "title", "Updated Java",
            "body", "Updated API testing content",
            "userId", 1
        );

        given()
            .spec(requestSpec)
            .pathParam("id", 1)
            .body(requestBody)
        .when()
            .put("/posts/{id}")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("title", equalTo("Updated Java"))
            .body("body", equalTo("Updated API testing content"));
    }
}