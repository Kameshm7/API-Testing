package fakeapi_coverphotos;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetCoverPhotoById {

@Test
public void getCoverPhotoById() {

given()
.pathParam("id",1)

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")

.then()
.statusCode(200)
.body("id",equalTo(1))
.log().all();

}
}