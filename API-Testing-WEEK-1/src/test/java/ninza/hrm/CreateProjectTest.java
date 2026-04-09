package ninza.hrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateProjectTest {

    public static void main(String[] args) {

        // Pre-condition
        RestAssured.given()
        .contentType(ContentType.XML)
        .body("<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
                + "<Project>"
                + "<createdBy>PIXEL1408</createdBy>"
                + "<projectName>PIXELS</projectName>"
                + "<status>Ongoing</status>"
                + "<teamSize>0</teamSize>"
                + "</Project>")

        // HTTP Method
        .when()
        .post("http://49.249.28.218:8091/addProject")

        // Response
        .then()
        .log().all();
    }
}