package day1;
 
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
 
/*
given()
content type, set cookies, add auth, add param, set headers info etc..
when()
get, post,put, delete
then()
validate status code, extract response, extract headers cookies & response body..
*/

public class HTTPRequest {
 
    String id; // use string because reqres returns string
 
    @Test(priority = 1)
    void getUser() {
        given()
        .when()
            .get("https://reqres.in/api/users?page=2")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .log().all();
    }
 
    @Test(priority = 2)
    void CreateUser() {
        HashMap<String, String> data = new HashMap<String, String>();
        data.put("name", "Pavan");
        data.put("job", "Tester");
 
        id = given()
                .contentType("application/json")
                .body(data) // ✅ valid JSON serialization
            .when()
                .post("https://reqres.in/api/users")
            .then()
                .statusCode(201) // ✅ should return 201 Created
                .log().all()
                .extract()
                .path("id");
 
        System.out.println("Created User ID: " + id);
    }
 
    @Test(priority = 3, dependsOnMethods = {"CreateUser"})
    void updateUser() {
        HashMap<String, String> data = new HashMap<String, String>();
        data.put("name", "Jack");
        data.put("job", "API Tester");
 
        given()
            .contentType("application/json")
            .body(data)
        .when()
            .put("https://reqres.in/api/users/" + id) // ✅ added '/'
        .then()
            .statusCode(200)
            .log().all();
    }
}