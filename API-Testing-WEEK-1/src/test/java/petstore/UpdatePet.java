package petstore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdatePet {

    @Test
    public void updatePet() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        HashMap<String,Object> body = new HashMap<>();

        body.put("id",101);
        body.put("name","UpdatedDog");

        List<String> photo = new ArrayList<>();
        photo.add("url1");

        body.put("photoUrls",photo);
        body.put("status","sold");

        given()

                .contentType(ContentType.JSON)
                .body(body)

        .when()

                .put("/pet")

        .then()

                .statusCode(200)
                .body("name",equalTo("UpdatedDog"))
                .body("status",equalTo("sold"))
                .log().all();
    }
}