package dummy;

import io.restassured.RestAssured;

public class DummyGetTest {
 public static void main(String[] args) {
	 RestAssured.given()

		.when()
		    .get("https://dummy.restapiexample.com/api/v1/employees")

		.then()
		    .statusCode(200)
		    .log().all();

}
}