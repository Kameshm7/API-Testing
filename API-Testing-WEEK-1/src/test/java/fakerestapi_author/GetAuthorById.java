package fakerestapi_author;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetAuthorById {

@Test
public void getAuthorById() {

given()
.pathParam("id",1)

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/Authors/{id}")

.then()
.statusCode(200)
.body("id",equalTo(1))
.log().all();

}
}