package fakerestapi_books;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteBook {

@Test
public void deleteBook() {

given()

.pathParam("id",501)

.when()

.delete("https://fakerestapi.azurewebsites.net/api/v1/Books/{id}")

.then()

.statusCode(200)
.log().all();

}
}