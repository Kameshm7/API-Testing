package fakerestapi_Activity;


import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetSingleActivity {

@Test
public void getSingleActivity() {

    given()
        .pathParam("id",1)

    .when()
        .get("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")

    .then()
        .statusCode(200)
        .body("id",equalTo(1))
        .log().all();
}
}