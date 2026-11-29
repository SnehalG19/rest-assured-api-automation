package jar;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class FirstApiTest extends BaseTest {

	//1.Get: Retrieve a post
	@Test
	public void getPostTest() {
		given()
			.spec(requestSpec)
			.pathParam("id",1)
		.when()
			.get("/posts/{id}")
		.then()
			.statusCode(200)
			.body("id", equalTo(1))
			.body("userId", equalTo(1))
			.body("title", notNullValue());
	}
		//post: create post	
    @Test
    public void createPostTest() {

        given()
        	.spec(requestSpec)
            .body("{\"title\":\"Learning REST Assured\","
                + "\"body\":\"My first API automation test\","
                + "\"userId\":1}")
        .when()
            .post("/posts")

		.then()
			.statusCode(201)
		    .body("title", equalTo("Learning REST Assured"))
		    .body("body", equalTo("My first API automation test"))
		    .body("userId", equalTo(1));
		
		    }
    //3. Put: update the details of post
    @Test
    public void updatepostTest() {
    	
    	given()
    	.spec(requestSpec)
    	.pathParam("id",1)
        .body("{\"id\":1,"
        	+ "\"title\":\"Updated Title\","
            + "\"body\":\"Updated body\","
            + "\"userId\":1}")
        .when()
        	.put("/posts/{id}")
        .then()
        	.statusCode(200)
        	.body("title",equalTo("Updated Title"))
        	.body("body",equalTo("Updated body"))
        	.body("userId", equalTo(1));
    }
    //4. Delete: Delete the Post
    @Test
    public void deletepostTest() {
    	given()
    	.spec(requestSpec)
			.pathParam("id",1)
		.when()
			.delete("/posts/{id}")
		.then()
			.statusCode(200);
    }
    //5. Get: filter post using query parameter
    @Test
    public void getPostsByUserTest() {
    	
    	given()
    		.spec(requestSpec)
    		.queryParam("userid", 1)
    	.when()
    		.get("/posts")
    	.then()
    		.statusCode(200)
    		.body("userId", hasItem(1));	
    		
    }
    //6. Get negative Test
    @Test
    public void getInvalidpostTest() {
    	given()
		.spec(requestSpec)
		.pathParam("id", 9999)
	.when()
		.get("/posts/{id}")
	.then()
		.statusCode(404);
    }
    
    //7.time validation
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
}


