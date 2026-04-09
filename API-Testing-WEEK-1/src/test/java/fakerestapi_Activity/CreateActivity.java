package fakerestapi_Activity;


import org.testng.annotations.Test;
import io.restassured.http.ContentType;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateActivity {

@Test
public void createActivity() {

HashMap<String,Object> body = new HashMap<>();

body.put("id",101);
body.put("title","Learn RestAssured");
body.put("dueDate","2026-03-12T02:35:32.703Z");
body.put("completed",false);

given()

    .contentType(ContentType.JSON)
    .body(body)

.when()

    .post("https://fakerestapi.azurewebsites.net/api/v1/Activities")

.then()

    .statusCode(200)
    .body("title",equalTo("Learn RestAssured"))
    .log().all();

}
}