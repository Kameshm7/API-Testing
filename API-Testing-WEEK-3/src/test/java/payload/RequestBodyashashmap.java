package payload;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.HashMap;

public class RequestBodyashashmap {

    public static void main(String[] args) {

        HashMap<String,Object> json_body = new HashMap<String,Object>();
        json_body.put("createdBy","kamesh");
        json_body.put("projectName","HRM_Project_22");
        json_body.put("status","Completed");
        json_body.put("teamSize",0);

        RestAssured
        .given()
        .contentType(ContentType.JSON)
        .body(json_body)

        .when()
        .post("http://49.249.28.218:8091/addProject")

        .then()
        .log().all();
    }
}