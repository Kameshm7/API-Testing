package StepDefnition;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class NinzaSteps {

    Response response;
    HashMap<String, Object> body;


    static String projectId;


    @Given("ninza have project details")
    public void createProject() {
        baseURI = "http://49.249.28.218:8091";

        body = new HashMap<>();
        body.put("createdBy", "kamesh");
        body.put("projectName", "HRM_Project_" + System.currentTimeMillis());
        body.put("status", "Created");
        body.put("teamSize", 0);
    }

    @When("ninza send POST request to {string}")
    public void sendPost(String endpoint) {
        response = given()
                .contentType("application/json")
                .body(body)
                .when()
                .post(endpoint);

        response.prettyPrint();

        projectId = response.jsonPath().getString("projectId");
        System.out.println("PROJECT ID: " + projectId);
    }

    @Then("ninza response status should be {int}")
    public void verifyStatus(int code) {
        response.then().statusCode(code);
    }


    @Given("ninza have project id")
    public void setProjectId() {
        baseURI = "http://49.249.28.218:8091";
    }

    @When("ninza send GET request to {string}")
    public void sendGet(String endpoint) {
        response = when().get(endpoint.replace("{projectId}", projectId));
        response.prettyPrint();
    }

    @Then("response should contain project name")
    public void verifyProjectName() {
        assertThat(response.jsonPath().getString("projectName"), notNullValue());
    }

    @Given("ninza have updated project details")
    public void updateProject() {
        baseURI = "http://49.249.28.218:8091";

        body = new HashMap<>();
        body.put("createdBy", "Aruns");
        body.put("projectName", "Updated_Project");
        body.put("status", "Completed");
        body.put("teamSize", 0);
    }

    @When("ninza send PATCH request to {string}")
    public void sendPatch(String endpoint) {
        response = given()
                .contentType("application/json")
                .body(body)
                .when()
                .patch(endpoint.replace("{projectId}", projectId));
    }

    @Then("response should contain updated name")
    public void verifyUpdatedName() {
        assertThat(response.jsonPath().getString("projectName"), equalTo("Updated_Project"));
    }

    @When("ninza send DELETE request to {string}")
    public void sendDelete(String endpoint) {
        response = when().delete(endpoint.replace("{projectId}", projectId));
    }
}