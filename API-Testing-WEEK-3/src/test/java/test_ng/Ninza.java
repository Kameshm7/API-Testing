package test_ng;

import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;

public class Ninza {

    @DataProvider(name = "x")
    public Object[][] givingvalues() {
        return new Object[][]{
                {"kamesh", "API_Project_1000", "Created", 0},
                {"shiva", "API_Project_2000", "Created", 0},
                {"arun", "API_Project_3000", "Created", 0},
                {"Jai", "API_Project_4000", "Completed", 0},
                {"amudhan", "API_Project_5000", "Completed", 0}
        };
    }

    @Test(dataProvider = "x")
    public void createProject(String createdBy, String projectName, String status, int teamSize) {

        HashMap<String, Object> body = new HashMap<>();
        body.put("createdBy", createdBy);
        body.put("projectName", projectName );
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