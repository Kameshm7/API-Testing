package fakeapi_coverphotos;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetCoverPhotoByBookId {

@Test
public void getCoverPhotoByBookId() {

given()
.pathParam("idBook",1)

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/books/covers/{idBook}")

.then()
.statusCode(200)
.log().all();

}
}