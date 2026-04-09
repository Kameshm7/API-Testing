package ParametersCURD;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class GetParticularProject {

    @Test
    public void getParticularProjectId() {

        RestAssured.given()
        .pathParam("projectId","NH_PROJ_3396")

        .when()
        .get("http://49.249.28.218:8091/project/{projectId}")

        .then()
        .log().all();
    }
}