package StepDefnition;
import pojo.ProjectPOJO;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
public class Assignment {

    Response response;
    ProjectPOJO body;
    String projectId;
    @Given("ninza have a project details {string} {string} {string} {int}")
    public void createProjectfor(String createdBy, String projectName, String status, int teamSize) {

        baseURI = "http://49.249.28.218:8091";

        body = new ProjectPOJO(
                createdBy,
                projectName + "_" + System.currentTimeMillis(),
                status,
                teamSize
        );
    }
    @When("ninza send POST request to the {string}")
    public void sendPostfor(String endpoint) {

        response = given()
                .contentType("application/json")
                .body(body)
                .when()
                .post(endpoint);

        response.prettyPrint();

        projectId = response.jsonPath().getString("projectId");
        System.out.println("PROJECT ID: " + projectId);
    }

    @Then("ninza response status must be {int}")
    public void verifyStatusfor(int code) {
        response.then().statusCode(code);
    }

    @Then("response should contain the  project id")
    public void verifyProjectIdfor() {
        assertThat(projectId, notNullValue());
    }
}

//public class assignment {
//
//  Response response;
//  
//  HashMap<String, Object> body;
//  String projectId;
//
//  @Given("ninza have a project details {string} {string} {string} {int}")
//  public void createProjectfor(String createdBy, String projectName, String status, int teamSize) {
//
//      baseURI = "http://49.249.28.218:8091";
//
//      body = new HashMap<>();
//       body.put("createdBy", createdBy);
//         body.put("projectName", projectName + "_" + System.currentTimeMillis());
//           body.put("status", status);
//      body.put("teamSize", teamSize);
//  }
//
//  @When("ninza send POST request to the {string}")
//  public void sendPostfor(String endpoint) {
//      response = given()
//              .contentType("application/json")
//              .body(body)
//              .when()
//              .post(endpoint);
//
//      response.prettyPrint();
//
//      projectId = response.jsonPath().getString("projectId");
//      System.out.println("PROJECT ID: " + projectId);
//  }
//
//  @Then("ninza response status must be {int}")
//  public void verifyStatusfor(int code) {
//      response.then().statusCode(code);
//  }
//
//  @Then("response should contain the  project id")
//  public void verifyProjectIdfor() {
//      assertThat(projectId, notNullValue());
//  }
//}