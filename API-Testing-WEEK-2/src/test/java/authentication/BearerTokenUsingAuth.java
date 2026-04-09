package authentication;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class BearerTokenUsingAuth {

@Test
public void bearerTokenAuthExamples() {

String token = "myToken123";

given()
    .auth().oauth2(token)

.when()
    .get("https://httpbin.org/bearer")

.then()
    .statusCode(200)
    .log().all();

}
}