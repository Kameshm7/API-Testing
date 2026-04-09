package Request_Chaining;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class API_Chaining_Using_NInza {

    @Test
    public void createProject() {
    	File json_file = new File("./src/main/resources/resource.json");

        Response res = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(json_file)

        .when()
                .post("http://49.249.28.218:8091/addProject");

 
        String projectId = res.jsonPath().get("projectId");

        System.out.println("Project ID: " + projectId);


        RestAssured.given()
                .pathParam("pid", projectId)

        .when()
                .get("http://49.249.28.218:8091/project/{pid}")

        .then()
                .statusCode(200)
                .log().all();


        RestAssured.given()
                .pathParam("pid", projectId)

        .when()
                .delete("http://49.249.28.218:8091/project/{pid}")

        .then()
                .statusCode(204)
                .log().all();
        
        File updateFile = new File("./src/main/resources/UpdateProject.json");

        RestAssured.given()
        .contentType(ContentType.JSON)
        .body(updateFile)

        .when()
        .put("http://49.249.28.218:8091/projects/"+projectId)

        .then()
        .log().all();
        
        
        
    }
}