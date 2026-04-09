package petstore;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UpdatePetForm {

    @Test
    public void updatePetForm() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        given()

                .pathParam("petId",101)
                .formParam("name","NewDog")
                .formParam("status","pending")

        .when()

                .post("/pet/{petId}")

        .then()

                .statusCode(200)
                .log().all();
    }
}