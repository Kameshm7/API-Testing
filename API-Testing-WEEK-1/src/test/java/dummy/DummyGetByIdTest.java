package dummy;

import io.restassured.RestAssured;

public class DummyGetByIdTest {
 public static void main(String[] args) {
	 RestAssured.given()

		.when()
		    .get("https://dummy.restapiexample.com/api/v1/employee/5")

		.then()
		    .log().all();

}
}
