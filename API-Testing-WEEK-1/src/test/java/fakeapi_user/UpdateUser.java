package fakeapi_user;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateUser {

@Test
public void updateUser() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",1);
body.put("userName","updatedUser");
body.put("password","updatedPass");

given()

.pathParam("id",1)
.contentType(ContentType.JSON)
.body(body)

.when()

.put("https://fakerestapi.azurewebsites.net/api/v1/Users/{id}")

.then()

.statusCode(200)
.body("userName",equalTo("updatedUser"))
.log().all();

}
}