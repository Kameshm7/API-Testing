package payload;
import io.restassured.*;
import io.restassured.http.ContentType;

import org.testng.annotations.*;
import java.io.File;
public class Rest_Body_From_Externel_Files {
	@Test
	public void createProject()
	{
		File json_File = new File("./src/test/resources/CreateProject.json");
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(json_File)
		
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then().log().all();
		
	}
	
	
	

}
