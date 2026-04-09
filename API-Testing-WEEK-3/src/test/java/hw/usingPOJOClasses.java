package hw;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import hw.CreateUser;

public class usingPOJOClasses {
	@Test
	public void create() {
		CreateUser cu=new CreateUser();
		
		cu.setId(0);
		cu.setUsername("kamesh");
		cu.setFirstName("kamesh");
		cu.setLastName("m");
		cu.setEmail("kamesh@gmail.com");
		cu.setPassword("443323232");
		cu.setPhone("1234567899");
		cu.setUserStatus(0);
		
		given()
		.contentType(ContentType.JSON)
		.body(cu)
		
		.when()
		.post("https://petstore.swagger.io/v2/user")
		
		.then().log().all()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L))
		.header("Content-Type","application/json");
		
	}

}
