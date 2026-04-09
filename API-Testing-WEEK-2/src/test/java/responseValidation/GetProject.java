package responseValidation;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetProject {

    @Test
    public void getSingleProject() {

        given()
            .pathParam("projectId","NH_PROJ_026")

        .when()
            .get("http://49.249.28.218:8091/project/{projectId}")

        .then()
            .log().all()

            
            .assertThat()
            .statusCode(200)
            .statusLine(containsString("HTTP"))

           
            .header("Content-Type", containsString("application/json"))
            .header("Server", notNullValue())

           
            .time(lessThan(5000L))

           
            .body("projectId", equalTo("NH_PROJ_026"))
            .body("createdBy", notNullValue())
            .body("status", anyOf(equalTo("Created"), equalTo("On Going")))
            .body("$", notNullValue());   
    }
}