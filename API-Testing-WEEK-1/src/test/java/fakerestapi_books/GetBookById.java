package fakerestapi_books;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetBookById {

@Test
public void getBookById() {

given()
.pathParam("id",1)

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/Books/{id}")

.then()
.statusCode(200)
.body("id", equalTo(1))
.log().all();

}
}