package fakeapi_user;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAllUsers {

@Test
public void getAllUsers() {

given()

.when()
.get("https://fakerestapi.azurewebsites.net/api/v1/Users")

.then()
.statusCode(200)
.log().all();

}
}