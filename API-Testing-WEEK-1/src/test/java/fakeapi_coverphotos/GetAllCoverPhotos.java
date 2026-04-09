package fakeapi_coverphotos;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAllCoverPhotos {

@Test
public void getAllCoverPhotos() {

given()

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos")

.then()
.statusCode(200)
.log().all();

}
}