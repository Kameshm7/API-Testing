package Request_Chaining;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class API_Chaining_2 {

    String projectId;

    @Test
    public void createProject() {

        File json_file = new File("./src/main/resources/resource.json");

        Response res = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(json_file)

        .when()
                .post("http://49.249.28.218:8091/addProject");

        projectId = res.jsonPath().get("projectId");
        System.out.println("Project ID: " + projectId);
    }


    @Test(dependsOnMethods = "createProject")
    public void getProject() {

        RestAssured.given()
                .pathParam("pid", projectId)

        .when()
                .get("http://49.249.28.218:8091/project/{pid}")

        .then()
                .statusCode(200)
                .log().all();
    }

    @Test(dependsOnMethods = "getProject")
    public void updateProject() {

        File updateFile = new File("./src/main/resources/UpdateProject.json");

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(updateFile)

        .when()
        .put("http://49.249.28.218:8091/project/"+projectId)

        .then()
                .log().all();
    }

    @Test(dependsOnMethods = "updateProject")
    public void deleteProject() {

        RestAssured.given()
                .pathParam("pid", projectId)

        .when()
                .delete("http://49.249.28.218:8091/project/{pid}")

        .then()
                .statusCode(204)
                .log().all();
    }
}