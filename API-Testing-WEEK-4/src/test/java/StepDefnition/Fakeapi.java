package StepDefnition;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.HashMap;

import static io.restassured.RestAssured.*;

public class Fakeapi {

    Response response;
    HashMap<String, Object> body;

    String baseUrl = "https://fakerestapi.azurewebsites.net/api/v1";

    @Given("fakerest user sets base URL")
    public void setBaseURL() {
        baseURI = baseUrl;
    }

    // 🔹 GET
    @When("fakerest user sends GET request to {string}")
    public void sendGet(String endpoint) {
        response = given()
                .log().all()
                .when()
                .get(endpoint);

        response.then().log().all();
    }

    // 🔹 POST
    @Given("fakerest user prepares book data")
    public void prepareBookData() {
        baseURI = baseUrl;

        body = new HashMap<>();
        body.put("id", 101);
        body.put("title", "API Testing Book");
        body.put("description", "Learning RestAssured");
        body.put("pageCount", 200);
        body.put("excerpt", "Sample excerpt");
        body.put("publishDate", "2026-03-24T00:00:00.000Z");
    }

    @When("fakerest user sends POST request to {string}")
    public void sendPost(String endpoint) {
        response = given()
                .contentType("application/json")
                .body(body)
                .log().all()
                .when()
                .post(endpoint);

        response.then().log().all();
    }

    // 🔹 PUT
    @Given("fakerest user prepares updated book data")
    public void prepareUpdatedData() {
        baseURI = baseUrl;

        body = new HashMap<>();
        body.put("id", 1);
        body.put("title", "Updated Book");
        body.put("description", "Updated Desc");
        body.put("pageCount", 300);
        body.put("excerpt", "Updated excerpt");
        body.put("publishDate", "2026-03-24T00:00:00.000Z");
    }

    @When("fakerest user sends PUT request to {string}")
    public void sendPut(String endpoint) {
        response = given()
                .contentType("application/json")
                .body(body)
                .log().all()
                .when()
                .put(endpoint);

        response.then().log().all();
    }

    // 🔹 DELETE
    @When("fakerest user sends DELETE request to {string}")
    public void sendDelete(String endpoint) {
        response = given()
                .log().all()
                .when()
                .delete(endpoint);

        response.then().log().all();
    }

    // 🔹 COMMON VALIDATION
    @Then("fakerest user verifies status code is {int}")
    public void verifyStatus(int code) {
        response.then().statusCode(code);
    }
}