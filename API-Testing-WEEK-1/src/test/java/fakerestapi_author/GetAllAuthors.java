package fakerestapi_author;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAllAuthors {

@Test
public void getAllAuthors() {

given()

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/Authors")

.then()
.statusCode(200)
.log().all();

}
}