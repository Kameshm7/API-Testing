package petstore;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetPetByStatus {

    @Test
    public void getStatus() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        given()

                .queryParam("status","available")

        .when()

                .get("/pet/findByStatus")

        .then()

                .statusCode(200)
                .log().all();
    }
}