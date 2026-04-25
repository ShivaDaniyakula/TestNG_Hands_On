package Day4;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.Assert;
 

//Approach1
public class ParsingJsonResponse {
	
	@Test
	void TestParsing()
	{
		given()
		.contentType(ContentType.JSON)
		.when()
		.get("http://localhost:3000/store")
		.then()
		.statusCode(200)
		.header("Content-Type","application/json; charset=utf-8")
		.body("book[3].title",equalTo("The Lord of the Rings"));
		
	}
	
	//Approach2
	Response res=given()
			.contentType("ContentType.JSON")
			
			.when()
			.get("http://localhost:3000/store");
	Assert.assertEquals(res.getStatusCode(),200);
	Assert.assertEquals(res.header("Content-Type"),"application/json; charset-utf-8");
	String bookname=res.jsonPath().get("book[3].title").toString();
	Assert.assertEquals(bookname,"The Lord of the Rings");
			

}
