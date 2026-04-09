package ParametersCURD;
import io.restassured.RestAssured;
import org.testng.annotations.Test;


public class GetPetStatus_usingQueryParameter {
	  @Test
	    public void getPetByStatus() {

	        RestAssured.given()
	        .queryParam("status","available")

	        .when()
	        .get("https://petstore.swagger.io/v2/pet/findByStatus")

	        .then()
	        .log().all();

}
}
