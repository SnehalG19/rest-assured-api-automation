package jar.tests;

import java.util.Map;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import jar.BaseTest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CreatePostTest extends BaseTest {

    static Stream<Arguments> postRequestData() {
        return Stream.of(
            Arguments.of("Java Learning", "Learning REST Assured", 1),
            Arguments.of("API Testing", "Practising automation", 2),
            Arguments.of("Selenium", "Learning WebDriver", 3)
        );
    }

    @ParameterizedTest
    @MethodSource("postRequestData")
    public void createPostTest(String title, String body, int userId) {

        Map<String, Object> requestBody = Map.of(
            "title", title,
            "body", body,
            "userId", userId
        );

        given()
            .spec(requestSpec)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo(title))
            .body("body", equalTo(body))
            .body("userId", equalTo(userId))
            .body("id", notNullValue());
    }
}