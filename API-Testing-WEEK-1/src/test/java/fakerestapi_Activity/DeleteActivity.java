package fakerestapi_Activity;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteActivity {

@Test
public void deleteActivity() {

given()

    .pathParam("id",101)

.when()

    .delete("https://fakerestapi.azurewebsites.net/api/v1/Activities/{id}")

.then()

    .statusCode(200)
    .log().all();
}
}