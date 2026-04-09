package ninza.hrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetProjectById {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		
					.when()
						.get("http://49.249.28.218:8091/project/NH_PROJ_2924")
					
					.then()
						.log().all();
	}


}
