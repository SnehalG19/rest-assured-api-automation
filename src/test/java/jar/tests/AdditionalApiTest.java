package jar.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import jar.BaseTest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class AdditionalApiTest extends BaseTest {

    static Stream<Arguments> postTestData() {
        return Stream.of(
            Arguments.of(1, 200),
            Arguments.of(2, 200),
            Arguments.of(9999, 404)
        );
    }

    @ParameterizedTest
    @CsvSource({
        "1, 200",
        "5, 200",
        "9999, 404"
    })
    public void getPostStatusTest(int id, int expectedStatus) {

        given()
            .spec(requestSpec)
            .pathParam("id", id)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(expectedStatus);
    }

    @ParameterizedTest
    @ValueSource(ints = {9999, 10000, 10001})
    public void getInvalidPostTest(int id) {

        given()
            .spec(requestSpec)
            .pathParam("id", id)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(404);
    }

    @ParameterizedTest
    @MethodSource("postTestData")
    public void getPostStatusTestUsingMethodSource(int id, int expectedStatus) {

        given()
            .spec(requestSpec)
            .pathParam("id", id)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(expectedStatus);
    }

    @Test
    public void getPostsByUserTest() {

        given()
            .spec(requestSpec)
            .queryParam("userId", 1)
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("userId", hasItem(1));
    }

    @Test
    public void getPostResponseTimeTest() {

        given()
            .spec(requestSpec)
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .time(lessThan(5000L));
    }

    @Test
    public void validatePostSchemaTest() {

    	System.out.println(
    		    getClass().getClassLoader().getResource("schemas/post-schema.json")
    		);
        given()
            .spec(requestSpec)
        .when()
            .get("/posts/1")
        .then()
            .log().ifValidationFails()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }
}