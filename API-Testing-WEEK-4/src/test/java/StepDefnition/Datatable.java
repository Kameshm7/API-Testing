package StepDefnition;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Datatable {

    Response response;
    HashMap<String, Object> body;

    @Given("user has project details")
    public void user_has_project_details(DataTable dataTable) {

        Map<String, String> data = dataTable.asMap(String.class, String.class);

        body = new HashMap<>();
        body.put("createdBy", data.get("createdBy"));
        body.put("projectName", data.get("projectName"));
        body.put("status", data.get("status"));
        body.put("teamSize", Integer.parseInt(data.get("teamSize")));
    }

    @When("user sends POST request")
    public void user_sends_post_request() {

        baseURI = "http://49.249.28.218:8091";

        response = given()
                .contentType("application/json")
                .body(body)
                .when()
                .post("/addProject");
    }

    @Then("user should get status code {int}")
    public void user_should_get_status_code(Integer code) {

        response.then().assertThat().statusCode(code);
    }

    @Given("user has multiple project details")
    public void user_has_multiple_project_details(DataTable dataTable) {

        List<Map<String, String>> dataList = dataTable.asMaps(String.class, String.class);

        baseURI = "http://49.249.28.218:8091";

        for (Map<String, String> data : dataList) {

            HashMap<String, Object> body = new HashMap<>();
            body.put("createdBy", data.get("createdBy"));
            body.put("projectName", data.get("projectName"));
            body.put("status", data.get("status"));
            body.put("teamSize", Integer.parseInt(data.get("teamSize")));

            given()
                    .contentType("application/json")
                    .body(body)
                    .when()
                    .post("/addProject")
                    .then()
                    .assertThat().statusCode(201);
        }
    }
}