package jar.tests;

import org.junit.jupiter.api.Test;

import jar.BaseTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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
    
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3})
    public void getMultiplePostsTest(int id) {

        given()
            .spec(requestSpec)
            .pathParam("id", id)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(200)
            .body("id", equalTo(id));
    }
}