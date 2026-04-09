package StepDefnition;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class PetStoreSteps {

    Response response;
    HashMap<String, Object> body;
    int petId = 101;

    @Given("I have pet details with id, name and status")
    public void createPetData() {
        baseURI = "https://petstore.swagger.io/v2";

        body = new HashMap<>();
        body.put("id", petId);
        body.put("name", "doggie");
        body.put("status", "available");
    }

    @When("I send POST request to {string}")
    public void sendPost(String endpoint) {
        response = given()
                .contentType("application/json")
                .body(body)
                .when()
                .post(endpoint);
    }

    @Then("I should get status code {int}")
    public void verifyStatus(int code) {
        response.then().statusCode(code);
    }

    @Then("response should contain pet id")
    public void verifyPetId() {
        assertThat(response.jsonPath().getInt("id"), equalTo(petId));
    }


    @Given("I have pet id")
    public void getPetId() {
        baseURI = "https://petstore.swagger.io/v2";
    }

    @When("I send GET request to {string}")
    public void sendGet(String endpoint) {
        response = when().get(endpoint.replace("{petId}", String.valueOf(petId)));
    }

    @Then("response should contain pet name")
    public void verifyName() {
        assertThat(response.jsonPath().getString("name"), notNullValue());
    }


    @Given("I have updated pet details")
    public void updateData() {
        baseURI = "https://petstore.swagger.io/v2";

        body = new HashMap<>();
        body.put("id", petId);
        body.put("name", "updatedDog");
        body.put("status", "sold");
    }

    @When("I send PUT request to {string}")
    public void sendPut(String endpoint) {
        response = given()
                .contentType("application/json")
                .body(body)
                .when()
                .put(endpoint);
    }

    @Then("response should contain updated status")
    public void verifyUpdatedStatus() {
        assertThat(response.jsonPath().getString("status"), equalTo("sold"));
    }


    @Given("I have pet id to delete")
    public void deleteId() {
        baseURI = "https://petstore.swagger.io/v2";
    }

    @When("I send DELETE request to {string}")
    public void sendDelete(String endpoint) {
        response = when().delete(endpoint.replace("{petId}", String.valueOf(petId)));
    }

    @Then("response should confirm deletion")
    public void verifyDelete() {
        assertThat(response.asString(), containsString(String.valueOf(petId)));
    }
}