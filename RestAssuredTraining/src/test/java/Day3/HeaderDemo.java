package Day3;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
public class HeaderDemo {
	
	@Test
	void Header()
	{
		
		given()
		
		.when()
		.get("www.google.com")
		
		
		.then()
		.header("Content-Type", "text/html; charset=ISO-8859-1")
		.and()
		.header("Server","gws");
		
		
		
	}
	
	@Test
	void TestHeadeer2()
	{
		
		Response res=given()
		
		.when()
		.get("www.google.com");
		String Header=res.getHeader("Content-Type");
		System.out.println("Header value"+Header);
		res.getHeaders();
	}
	

}
