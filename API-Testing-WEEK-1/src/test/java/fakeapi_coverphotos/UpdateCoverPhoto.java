package fakeapi_coverphotos;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateCoverPhoto {

@Test
public void updateCoverPhoto() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",1);
body.put("idBook",200);
body.put("url","https://example.com/updatedcover.jpg");

given()

.pathParam("id",1)
.contentType(ContentType.JSON)
.body(body)

.when()

.put("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")

.then()

.statusCode(200)
.body("url",equalTo("https://example.com/updatedcover.jpg"))
.log().all();

}
}