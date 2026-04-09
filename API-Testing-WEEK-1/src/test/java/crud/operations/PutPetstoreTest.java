package crud.operations;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PutPetstoreTest {

    public static void main(String[] args) {
    	
//pre-condition
        RestAssured.given()
        .contentType(ContentType.JSON)
        .body("{ \"id\":9223372036854775807, \"name\":\"ceaser\", \"status\":\"sold\" }")
//HTTP Method

        .when()
        .put("https://petstore.swagger.io/v2/pet")
        
//Response Section

        .then()
        .statusCode(200)
        .log().all();
    }
}