package fakeapi_user;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteUser {

@Test
public void deleteUser() {

given()

.pathParam("id",501)

.when()

.delete("https://fakerestapi.azurewebsites.net/api/v1/Users/{id}")

.then()

.statusCode(200)
.log().all();

}
}