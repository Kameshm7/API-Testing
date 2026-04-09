package ParametersCURD;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import java.io.File;

public class UploadImage {

    @Test
    public void uploadPetImage() {

    	File file = new File("C:/Users/Kamesh/Downloads/WhatsApp Image 2025-12-25 at 11.30.57 AM.jpeg");
        RestAssured.given()

        .pathParam("petId", 101)

        .multiPart("file", file)
        .formParam("additionalMetadata", "Pet Image Upload")

        .when()
        .post("https://petstore.swagger.io/v2/pet/{petId}/uploadImage")

        .then()
        .log().all();
    }
}