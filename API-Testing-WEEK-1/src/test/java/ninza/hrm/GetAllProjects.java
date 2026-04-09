package ninza.hrm;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetAllProjects {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()

			//NH_PROJ_2874

		.when()
			.get("http://49.249.28.218:8091/projects")
		
		
		.then()
			.log().all();
	}

}
