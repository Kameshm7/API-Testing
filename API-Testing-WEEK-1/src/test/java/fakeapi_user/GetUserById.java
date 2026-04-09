package fakeapi_user;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetUserById {

@Test
public void getUserById() {

given()
.pathParam("id",1)

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/Users/{id}")

.then()
.statusCode(200)
.body("id",equalTo(1))
.log().all();

}
}