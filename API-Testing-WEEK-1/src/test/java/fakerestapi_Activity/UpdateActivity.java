package fakerestapi_Activity;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UpdateActivity {

@Test
public void updateActivity() {

String body = "{\n" +
        "\"id\":1,\n" +
        "\"title\":\"Updated Activity\",\n" +
        "\"dueDate\":\"2026-03-12T02:35:56.550Z\",\n" +
        "\"completed\":true\n" +
        "}";

given()

    .pathParam("id",1)
    .contentType(ContentType.JSON)
    .body(body)

.when()

    .put("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")

.then()

    .statusCode(200)
    .body("title",equalTo("Updated Activity"))
    .log().all();
}
}