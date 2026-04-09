package ninza.hrm;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateAProject {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
						.contentType(ContentType.JSON)
						.body("{\r\n"
								+ "  \"createdBy\": \"kamesh\",\r\n"
								+ "  \"projectName\": \"PIXELS\",\r\n"
								+ "  \"status\": \"Completed\",\r\n"
								+ "  \"teamSize\": 0\r\n"
								+ "}")
				
				//NH_PROJ_2874
				
						.when()
							.put("http://49.249.28.218:8091/project/NH_PROJ_2924")
						
						
						.then()
							.log().all();
	}

}
