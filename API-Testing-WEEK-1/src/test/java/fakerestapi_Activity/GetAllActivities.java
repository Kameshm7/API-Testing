package fakerestapi_Activity;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAllActivities {

@Test
public void getAllActivities() {

    given()

    .when()
        .get("https://fakerestapi.azurewebsites.net/api/v1/Activities")

    .then()
        .statusCode(200)
        .log().all();
}
}