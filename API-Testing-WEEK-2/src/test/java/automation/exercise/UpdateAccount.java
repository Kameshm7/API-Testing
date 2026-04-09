package automation.exercise;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateAccount {

    public static void main(String[] args) {

        RestAssured
        .given()
        .contentType(ContentType.URLENC)
        .formParam("name","kamesh")
        .formParam("email","kamesh789@test.com")
        .formParam("password","kamesh@123")

        .when()
        .put("https://automationexercise.com/api/updateAccount")

        .then()
        .log().all();
    }
}