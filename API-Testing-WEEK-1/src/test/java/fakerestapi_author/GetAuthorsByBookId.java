package fakerestapi_author;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAuthorsByBookId {

@Test
public void getAuthorsByBookId() {

given()
.pathParam("idBook",1)

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/Authors/authors/books/{idBook}")

.then()
.statusCode(200)
.log().all();

}
}