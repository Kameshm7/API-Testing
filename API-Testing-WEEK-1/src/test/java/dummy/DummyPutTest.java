package dummy;

import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DummyPutTest {
	 public static void main(String[] args) {
		 HashMap<String, Object> body = new HashMap<>();

	        body.put("name", "employee");
	        body.put("salary", "135000");
	        body.put("age", "24");


	        RestAssured.given()
	            .contentType(ContentType.JSON)
	            .body(body)

	       
	        .when()
	            .put("https://dummy.restapiexample.com/api/v1/update/5958")

	       
	        .then()
	            .log().all();
	    }
}
