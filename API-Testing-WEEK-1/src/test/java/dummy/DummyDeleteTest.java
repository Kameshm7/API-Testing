package dummy;

import io.restassured.RestAssured;

public class DummyDeleteTest {

	public static void main(String[] args) {

		RestAssured.given()

		.when()
		    .delete("https://dummy.restapiexample.com/api/v1/delete/5958")

		.then()
		    .log().all();

	}
}