package fakeapi_coverphotos;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateCoverPhoto {

@Test
public void createCoverPhoto() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",501);
body.put("idBook",100);
body.put("url","https://example.com/cover.jpg");

given()

.contentType(ContentType.JSON)
.body(body)

.when()

.post("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos")

.then()

.statusCode(200)
.body("url",equalTo("https://example.com/cover.jpg"))
.log().all();

}
}