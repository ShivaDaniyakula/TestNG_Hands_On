package Day3;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
public class CookiesDemo {
	

@Test	
	void TestCookies()
	{
	
	Response res=given()
	
	.when()
	.get("www.google.com/");
	String cookie_value=res.getCookie("NID");
	System.out.println("cookie value"+cookie_value);
	//.then()
	//.statusCode(200)
	//System.out.println("Cookies response "+res);
	//.log().all();
	
	
	}

private String getCookies(String string) {
	// TODO Auto-generated method stub
	return null;
}

}
