package jar;

import org.junit.jupiter.api.BeforeEach;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
public class BaseTest {

	protected RequestSpecification requestSpec;
	
	@BeforeEach
	public void setUp() {
		requestSpec = new RequestSpecBuilder()
				.setBaseUri("https://jsonplaceholder.typiCode.com")
				.setContentType(ContentType.JSON)
				.build();
	}
}
