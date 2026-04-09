package fakerestapi_books;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateBook {

@Test
public void createBook() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",501);
body.put("title","API Testing Book");
body.put("description","RestAssured Practice");
body.put("pageCount",250);
body.put("excerpt","Testing APIs");
body.put("publishDate","2026-03-12T02:57:49.254Z");

given()

.contentType(ContentType.JSON)
.body(body)

.when()

.post("https://fakerestapi.azurewebsites.net/api/v1/Books")

.then()

.statusCode(200)
.body("title", equalTo("API Testing Book"))
.log().all();

}
}