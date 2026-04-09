package petstore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreatePetUsingHashMap {

    @Test
    public void createPet() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        HashMap<String,Object> body = new HashMap<>();

        body.put("id",102);
        body.put("name","Cat");

        List<String> photo = new ArrayList<>();
        photo.add("url1");

        body.put("photoUrls",photo);
        body.put("status","available");

        given()

                .contentType(ContentType.JSON)
                .body(body)

        .when()

                .post("/pet")

        .then()

                .statusCode(200)
                .body("name",equalTo("Cat"))
                .body("status",equalTo("available"))
                .log().all();
    }
}