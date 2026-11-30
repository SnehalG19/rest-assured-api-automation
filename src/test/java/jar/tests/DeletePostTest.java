package jar.tests;

import org.junit.jupiter.api.Test;

import jar.BaseTest;

import static io.restassured.RestAssured.given;

public class DeletePostTest extends BaseTest {

    @Test
    public void deletePostTest() {

        given()
            .spec(requestSpec)
            .pathParam("id", 1)
        .when()
            .delete("/posts/{id}")
        .then()
            .statusCode(200);
    }
}