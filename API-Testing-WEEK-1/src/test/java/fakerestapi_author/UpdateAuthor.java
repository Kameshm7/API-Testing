package fakerestapi_author;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateAuthor {

@Test
public void updateAuthor() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",1);
body.put("idBook",200);
body.put("firstName","UpdatedName");
body.put("lastName","UpdatedLast");

given()

.pathParam("id",1)
.contentType(ContentType.JSON)
.body(body)

.when()

.put("https://fakerestapi.azurewebsites.net/api/v1/Authors/{id}")

.then()

.statusCode(200)
.body("firstName",equalTo("UpdatedName"))
.log().all();

}
}