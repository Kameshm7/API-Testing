package petstore;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeletePet {

    @Test
    public void deletePet() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        given()

                .pathParam("petId",101)

        .when()

                .delete("/pet/{petId}")

        .then()

                .statusCode(200)
                .log().all();
    }
}