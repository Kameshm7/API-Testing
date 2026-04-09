package fakeapi_coverphotos;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteCoverPhoto {

@Test
public void deleteCoverPhoto() {

given()

.pathParam("id",501)

.when()

.delete("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/{id}")

.then()

.statusCode(200)
.log().all();

}
}