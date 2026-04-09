package automation.exercise;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetProducts {
	
	 public static void main(String[] args) {

	        RestAssured
	        .given()

	        .when()
	        .get("https://automationexercise.com/api/productsList")

	        .then()
	        .statusCode(200)
	        .log().all();

}
}
