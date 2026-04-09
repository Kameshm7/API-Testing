package payload;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBody_from_a_method {

    public static void main(String[] args) {

        // Pre-condition
        RestAssured
        .given()
        .contentType(ContentType.JSON)
        .body(payload.CreateAProject())

        // HTTP Method
        .when()
        .post("http://49.249.28.218:8091/addProject")

        // Response
        .then()
        .log().all();
    }
}