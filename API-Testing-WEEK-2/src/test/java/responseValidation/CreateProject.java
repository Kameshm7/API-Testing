package responseValidation;

import java.util.HashMap;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateProject {

    @Test
    public void createProjectTest() {

        HashMap<String,Object> reqBody = new HashMap<>();

        reqBody.put("createdBy", "kamesh");
        reqBody.put("projectName", "RestAssuredPro");
        reqBody.put("status", "Ongoing");
        reqBody.put("teamSize", 0);

        given()
            .baseUri("http://49.249.28.218:8091")
            .header("Content-Type","application/json")
            .body(reqBody)

        .when()
            .post("/addProject")

        .then()
            .log().all()
            .assertThat()
            .statusCode(201)
            .statusLine(containsString("HTTP"))

            .header("Content-Type", containsString("application/json"))
            .time(lessThan(5000L))
            .body("msg", equalTo("Successfully Added"))
            .body("createdBy", equalTo("kamesh"))
            .body("projectName", equalTo("RestAssuredPro"))
            .body("status", equalTo("Ongoing"))
            .body("projectId", notNullValue())
            .body("createdOn", notNullValue());
    }
}