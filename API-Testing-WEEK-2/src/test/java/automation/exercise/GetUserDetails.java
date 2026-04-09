package automation.exercise;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetUserDetails {

    public static void main(String[] args) {

        RestAssured
        .given()
        .contentType(ContentType.URLENC)
        .queryParam("email","kamesh789@test.com")

        .when()
        .get("https://automationexercise.com/api/getUserDetailByEmail")

        .then()
        .log().all();
    }
}