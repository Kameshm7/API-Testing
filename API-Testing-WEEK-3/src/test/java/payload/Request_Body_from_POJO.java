package payload;

import io.restassured.*;
import io.restassured.http.ContentType;
import createPojo.CreateProject;

import org.testng.annotations.*;
import java.io.File;

public class Request_Body_from_POJO {
	@Test
	public void createProject()
	{
		CreateProject obj=new CreateProject();
		obj.setCreatedBy("kamesh");
		obj.setProjectName("Sansh");
		obj.setStatus("Completed");
		obj.setTeamSize(0);
		
		
		
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(obj)
		
		
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then().log().all();
		 
	}
	
	

}
