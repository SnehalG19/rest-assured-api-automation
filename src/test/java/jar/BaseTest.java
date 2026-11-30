package jar;

import org.junit.jupiter.api.BeforeEach;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
public class BaseTest {

	protected RequestSpecification requestSpec;
	protected Properties properties = new Properties();
	@BeforeEach
	public void setUp() throws IOException {
		String env =System.getProperty("env", "qa");
		String configFile = "src/test/resources/config-" + env + ".properties";
		try(FileInputStream file = new FileInputStream(configFile)){
			properties.load(file);
		}
		
		
		requestSpec = new RequestSpecBuilder()
				.setBaseUri(properties.getProperty("baseUrl"))
				.setContentType(ContentType.JSON)
				.addHeader("Accept", "application/json")
				.build();
	}
}
