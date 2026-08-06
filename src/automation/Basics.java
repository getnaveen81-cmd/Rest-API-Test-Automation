package automation;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import  static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.PayLoad;

public class Basics {

	public static void main(String[] args) {
		
		/* given - all input details - query parameters, headers, authorization, body
		   when - submit the API - HTTP method, resource
		   then - validate the response */
		
		/*Flow 
		  -> Add place 
		  -> Update place with new Address 
		  -> Get place to validate if new address is present in response 
		  -> Delete place */
		
		/* validate if Add Place API is working as expected */
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String response = given().log().all().queryParam("key", "qaclick123")
		       .header("Content-Type","application/json")
		       .body(PayLoad.addPlace())
	    .when().post("maps/api/place/add/json")
	    .then().assertThat().statusCode(200).body("scope", equalTo("APP"))
	    .header("Server", "Apache/2.4.52 (Ubuntu)").extract().asString();
		System.out.println("--------------");
		System.out.println(response);
		
		JsonPath js = new JsonPath(response);
		String placeId = js.getString("place_id");
		System.out.println(placeId);
		
		

	}

}
