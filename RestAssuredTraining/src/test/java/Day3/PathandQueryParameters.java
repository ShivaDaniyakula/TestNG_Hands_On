package Day3;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
 
public class PathandQueryParameters {
	//https://reqres.in/api/users?page=2&id=5
	@Test
	void TestQueryandPathParemeter()
	{
		given()
		.pathParam("myPath","users") //path parameters
		.queryParam("page",2)		//query parameters
		.queryParam("id", 5)		//query parameters
		.when()
		.get("//https://reqres.in/api/{myPath}")
		
		
		
		.then()
		.statusCode(200)
		.log().all();
			}

}
