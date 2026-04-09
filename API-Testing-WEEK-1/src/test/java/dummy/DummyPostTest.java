package dummy;

import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DummyPostTest {
	 public static void main(String[] args) {
		 HashMap<String, Object> body = new HashMap<>();

	        body.put("name", "employee");
	        body.put("salary", "125000");
	        body.put("age", "22");


	        RestAssured.given()
	            .contentType(ContentType.JSON)
	            .body(body)

	       
	        .when()
	            .post("https://dummy.restapiexample.com/api/v1/create")

	       
	        .then()
	            .log().all();
	    }
}
