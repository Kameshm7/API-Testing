package petstore;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetPetById {

    @Test
    public void getPet() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        given()

                .pathParam("petId",101)

        .when()

                .get("/pet/{petId}")

        .then()

                .statusCode(200)
                .body("id",equalTo(101))
                .log().all();
    }
}