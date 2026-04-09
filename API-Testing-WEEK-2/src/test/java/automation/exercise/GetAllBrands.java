package automation.exercise;

import io.restassured.RestAssured;

public class GetAllBrands {
	public static void main(String[] args) {

        RestAssured
        .given()

        .when()
        .post("https://automationexercise.com/api/productsList")

        .then()
        .statusCode(200)
        .log().all();
    }

}
