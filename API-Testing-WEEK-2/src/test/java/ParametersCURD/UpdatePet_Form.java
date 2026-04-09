package ParametersCURD;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class UpdatePet_Form {

    @Test
    public void updatePetDetails() {

        RestAssured.given()

        .pathParam("petId", 101)

        .formParam("name", "Doggy")
        .formParam("status", "sold")

        .when()
        .post("https://petstore.swagger.io/v2/pet/{petId}")

        .then()
        .log().all();
    }
}