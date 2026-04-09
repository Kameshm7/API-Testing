package ninza.hrm;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DeleteProjectTest {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()

	

					.when()
						.delete("http://49.249.28.218:8091/project/NH_PROJ_2924")
					
					
					.then()
						.log().all();
	}

}
