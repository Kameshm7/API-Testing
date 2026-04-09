package StepDefnition;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class EmployeeSteps {

    Response response;
    HashMap<String, Object> body;

    @Given("User sets Base URI")
    public void setBaseURI() {
        baseURI = "http://49.249.28.218:8091";
    }

    @Given("User sets Content-Type as JSON")
    public void setContentType() {
        // optional
    }

    @Given("User has employee details {string} {string} {string} {string} {string} {string}")
    public void setEmployeeDetails(String empName, String designation, String email,
                                   String mobileNo, String role, String username) {

        body = new HashMap<>();

        // ✅ Optional: make username unique (safe for re-run)
        String uniqueUsername = username + System.currentTimeMillis();

        body.put("empName", empName);
        body.put("designation", designation);
        body.put("email", email);
        body.put("mobileNo", mobileNo);
        body.put("role", role);
        body.put("username", uniqueUsername);
        body.put("dob", "01/01/2000");
        body.put("experience", 2);
        body.put("project", "HRM");
    }

    @When("User sends POST request to {string}")
    public void sendPostRequest(String endpoint) {
        response = given()
                .log().all()
                .contentType("application/json")
                .body(body)
                .when()
                .post(endpoint);

        response.then().log().all();
    }

    // ✅ Correct status for POST
    @Then("User should get status code {int}")
    public void validateStatusCode(int statusCode) {
        response.then().statusCode(statusCode);
    }

    // ✅ FIXED: correct field name from response
    @Then("Response should contain employee name {string}")
    public void validateEmpName(String empName) {
        String actualName = response.jsonPath().getString("employeeName");
        assertThat(actualName, notNullValue());
        assertThat(actualName, equalTo(empName));
    }

    // ✅ VALIDATION 2: message
    @Then("Response should contain success message")
    public void validateMessage() {
        String msg = response.jsonPath().getString("msg");
        assertThat(msg, equalTo("Employee Added Successfully"));
    }
}