package petstore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.Arrays;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreatePetUsingPOJO {

    @Test
    public void createPet() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        Pet pet = new Pet();
        pet.setId(101);
        pet.setName("Doggy");
        pet.setPhotoUrls(Arrays.asList("url1"));
        pet.setStatus("available");

        given()

                .contentType(ContentType.JSON)
                .body(pet)

        .when()

                .post("/pet")

        .then()

                .statusCode(200)
                .body("name", equalTo("Doggy"))
                .body("status", equalTo("available"))
                .log().all();
    }
}