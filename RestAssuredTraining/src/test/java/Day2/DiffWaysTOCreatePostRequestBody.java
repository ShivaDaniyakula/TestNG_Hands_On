package Day2;


import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
/*
 Different Ways to Create Post Request Body
 Post Request body using HashMap
 Post Request body using org.Json
 Post Request body using POJO class
 Post Request body using external json file data
 */


public class DiffWaysTOCreatePostRequestBody {
  @Test
  public void testPostusingHashMap() {
	  
	  HashMap data=new HashMap();
	  data.put("name", "Jack");
	  data.put("location","France");
	  data.put("phone","123456");
	  
	  String courseArr[]= {"C", "C++"};
	  data.put("courses",courseArr);
	  
	  given()
	  
	  .contentType("application/json")
	  .body(data)
	  .when()
	  .post("htt://localhost:300/students")
	  
	  .then()
	  .statusCode(201)
	  .body("name",equalTo("Scott"))
	  .body("location", equalTo("France"))
	  .body("phone",equalTo("12345"))
	  //.body("location",equalTo("France"))
	  .body("courses[0]","C")
	  .body("courses[1]","C++")
	  .header("Content-Type","application/json;charset-utf-8");
	     
  }
 //Delete student record
 @Test
 void testDelete()
 {
	 given()
	 
	 .when()
	 .delete("htt://localhost:300/students/4")
	 
	 .then()
	 .statusCode(200);
	
 }


  //2.  Post Request body using org.Json

public void testPostusingJsonObject() {
	  
	  JSONObject data=new JSONObject();
	  data.put("name", "Scott");
	  data.put("location","France");
	  data.put("phone","123456");
	  
	  String courseArr[]= {"C", "C++"};
	  data.put("courses",courseArr);
	  
	  given()
	  
	  .contentType("application/json")
	  .body(data.toString())
	  .when()
	  .post("htt://localhost:300/students")
	  
	  .then()
	  .statusCode(201)
	  .body("name",equalTo("Scott"))
	  .body("location", equalTo("France"))
	  .body("phone",equalTo("12345"))
	  //.body("location",equalTo("France"))
	  .body("courses[0]","C")
	  .body("courses[1]","C++")
	  .header("Content-Type","application/json;charset-utf-8");
	     
}
@Test
void testDelete2()
{
	 given()
	 
	 .when()
	 .delete("htt://localhost:300/students/4")
	 
	 .then()
	 .statusCode(200);
	
}
//3. Post Request body using POJO class
@Test(priority=3)

public void testPostusingPOJO() {
	  
	POJOClass data=new POJOClass();
	data.setName("Jack");
	data.setLocation("Texas");
	data.setPhone("2131");
	String courseArr[]= {"C","C+"
	data.setCourses(courseArr);
	  
	  String courseArr[]= {"C", "C++"};
	  data.put("courses",courseArr);
	  
	  given()
	  
	  .contentType("application/json")
	  .body(data)
	  .when()
	  .post("htt://localhost:300/students")
	  
	  .then()
	  .statusCode(201)
	  .body("name",equalTo("Scott"))
	  .body("location", equalTo("France"))
	  .body("phone",equalTo("12345"))
	  //.body("location",equalTo("France"))
	  .body("courses[0]","C")
	  .body("courses[1]","C++")
	  .header("Content-Type","application/json;charset-utf-8");
	     
}
@Test
void testDelete3()
{
	 given()
	 
	 .when()
	 .delete("htt://localhost:300/students/4")
	 
	 .then()
	 .statusCode(200);
	
}
	
	//4.Post Request body using external json file data
	@Test
	void testPostusingExternalJson()
	{
		File f=new File(".\\body.json");
		FileReader fr=new FileReader(f);
		JSONTokener jt=new JSONTokener(fr);
		JSONObject data=new JSONObject(jt);
		  
		  given()
		  
		  .contentType("application/json")
		  .body(data.toString())
		  .when()
		  .post("htt://localhost:300/students")
		  
		  .then()
		  .statusCode(201)
		  .body("name",equalTo("Scott"))
		  .body("location", equalTo("France"))
		  .body("phone",equalTo("12345"))
		  //.body("location",equalTo("France"))
		  .body("courses[0]","C")
		  .body("courses[1]","C++")
		  .header("Content-Type","application/json;charset-utf-8");
		     
	}
	@Test
	void testDelete4()
	{
		 given()
		 
		 .when()
		 .delete("htt://localhost:300/students/4")
		 
		 .then()
		 .statusCode(200);
	}
	
}


