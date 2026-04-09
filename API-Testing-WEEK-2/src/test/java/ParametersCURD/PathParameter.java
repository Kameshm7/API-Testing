package ParametersCURD;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class PathParameter {

    @Test
    public void getParticularProjectId() {

        RestAssured.given()
        .pathParam("projectId", "NH_PROJ_3396")

        .when()
        .get("http://49.249.28.218:8091/project/{projectId}")

        .then()
        .log().all();
    }
}