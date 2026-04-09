package test_ng;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;

public class Ninza_Getter {

    @Test(dataProvider = "x", dataProviderClass = DataProviderClass.class)
    public void createProject(String createdBy, String projectName, String status, int teamSize) {

        HashMap<String, Object> body = new HashMap<>();
        body.put("createdBy", createdBy);
        body.put("projectName", projectName + System.currentTimeMillis());
        body.put("status", status);
        body.put("teamSize", teamSize);

        Response res =
                given()
                        .contentType("application/json")
                        .body(body)
                .when()
                        .post("http://49.249.28.218:8091/addProject");

        res.then().statusCode(201);

        System.out.println("Project Created: " + projectName);
    }
}