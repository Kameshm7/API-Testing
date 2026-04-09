package fakeapi_user;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateUser {

@Test
public void createUser() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",501);
body.put("userName","kamesh");
body.put("password","test123");

given()

.contentType(ContentType.JSON)
.body(body)

.when()

.post("https://fakerestapi.azurewebsites.net/api/v1/Users")

.then()

.statusCode(200)
.body("userName",equalTo("kamesh"))
.log().all();

}
}