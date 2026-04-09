package petstore;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.*;

public class UploadImage {

    @Test
    public void uploadImage() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        given()

                .pathParam("petId",101)
                .multiPart("file", new File("dog.jpg"))

        .when()

                .post("/pet/{petId}/uploadImage")

        .then()

                .statusCode(200)
                .log().all();
    }
}