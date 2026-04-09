package responseValidation;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Delete {

    @Test
    public void deleteProjectTest() {

        given()
            .baseUri("http://49.249.28.218:8091")

        .when()
            .delete("/project/NH_PROJ_103")

        .then()
            .log().all()
            .assertThat()

            // Status validations
            .statusCode(204)
            .statusLine(containsString("HTTP"))

            // Header validations
            .header("Server", notNullValue())
            .header("Connection", containsString("keep-alive"))

            // Response time validation
            .time(lessThan(5000L));
    }
}