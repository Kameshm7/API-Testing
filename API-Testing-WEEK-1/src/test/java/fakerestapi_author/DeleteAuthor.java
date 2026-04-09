package fakerestapi_author;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteAuthor {

@Test
public void deleteAuthor() {

given()

.pathParam("id",501)

.when()

.delete("https://fakerestapi.azurewebsites.net/api/v1/Authors/{id}")

.then()

.statusCode(200)
.log().all();

}
}