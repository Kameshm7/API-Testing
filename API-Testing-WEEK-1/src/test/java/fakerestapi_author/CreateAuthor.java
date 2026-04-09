package fakerestapi_author;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateAuthor {

@Test
public void createAuthor() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",501);
body.put("idBook",100);
body.put("firstName","kamesh");
body.put("lastName","m");

given()

.contentType(ContentType.JSON)
.body(body)

.when()

.post("https://fakerestapi.azurewebsites.net/api/v1/Authors")

.then()

.statusCode(200)
.body("firstName",equalTo("kamesh"))
.log().all();

}
}