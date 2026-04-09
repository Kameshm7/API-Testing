package responseValidation;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Update {

    @Test
    public void updateProjectTest() {

        RestAssured
        .given()
            .contentType(ContentType.JSON)
            .body("{\n" +
                    "\"createdBy\": \"kamesh\",\n" +
                    "\"projectName\": \"PIXELS\",\n" +
                    "\"status\": \"Completed\",\n" +
                    "\"teamSize\": 0\n" +
                  "}")

        .when()
            .put("http://49.249.28.218:8091/project/NH_PROJ_103")

        .then()
            .log().all()
            .assertThat()
            .statusCode(200)
            .statusLine(containsString("HTTP"))
            .header("Content-Type", containsString("application/json"))
            .time(lessThan(5000L))
            .body("projectId", equalTo("NH_PROJ_103"))
            .body("createdBy", notNullValue())
            .body("status", equalTo("Completed"));
    }
}