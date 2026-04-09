package hw;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class usingHashMap {
	@Test
	public void post() {
        HashMap<Object,Object> body=new HashMap<>();
		
		body.put("id", 0);
		body.put("username", "kamesh M");
		body.put("firstName", "kamesh");
		body.put("lastName", "m");
		body.put("email","kamesh@gmail.com");
		body.put("password", "12344");
		body.put("phone", "9487415400");
		body.put("userStatus", 0);
		
		given()
		.contentType(ContentType.JSON)
        .body(body)
        
        .when()
        .post("https://petstore.swagger.io/v2/user")



         .then()
         .log().all()
         .assertThat()
         .statusCode(200)
         .statusLine(containsString("HTTP"))
         .time(lessThan(5000L));
         

	}

}
