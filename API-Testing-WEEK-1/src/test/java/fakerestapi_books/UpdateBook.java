package fakerestapi_books;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateBook {

@Test
public void updateBook() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",1);
body.put("title","Updated API Book");
body.put("description","Updated Description");
body.put("pageCount",300);
body.put("excerpt","Updated Excerpt");
body.put("publishDate","2026-03-12T02:57:49.256Z");

given()

.pathParam("id",1)
.contentType(ContentType.JSON)
.body(body)

.when()

.put("https://fakerestapi.azurewebsites.net/api/v1/Books/{id}")

.then()

.statusCode(200)
.body("title", equalTo("Updated API Book"))
.log().all();

}
}