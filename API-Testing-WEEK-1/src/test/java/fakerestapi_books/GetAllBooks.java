package fakerestapi_books;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAllBooks {

@Test
public void getAllBooks() {

given()

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/Books")

.then()
.statusCode(200)
.log().all();

}
}