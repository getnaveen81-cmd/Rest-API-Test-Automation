package automation;

import files.ReUsableMethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.PayLoad;
import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Basics {

    public static void main(String[] args) throws IOException {
		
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
                .header("Content-Type", "application/json")
                .body(new String(Files
                        .readAllBytes(Paths.get("C:\\Users\\navee\\eclipse-workspace\\Rest_API_Automation\\resources\\AddPlace.json"))))
                .when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).body("scope", equalTo("APP"))
                .header("Server", "Apache/2.4.52 (Ubuntu)").extract().asString();
        System.out.println(response);

        JsonPath js = ReUsableMethods.rawToJson(response);
        String placeId = js.getString("place_id");
        System.out.println(placeId);


        /*Update place with new Address*/

        String newAddress = "168 sarjapur nature walk, INDIA";
        given().log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(PayLoad.updatePlace(placeId,newAddress))
                .put("/maps/api/place/update/json")
                .then().log().all().assertThat().statusCode(200)
                .body("msg", equalTo("Address successfully updated"));

        /* Get place to validate if new address is present in response */

        String getPlaceResponse = given().log().all()
                .queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)
                .when().get("/maps/api/place/get/json")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        JsonPath js1 = ReUsableMethods.rawToJson(getPlaceResponse);
        String actualAddress = js1.getString("address");

        System.out.println("updated new address is : " + actualAddress);
        Assert.assertEquals(actualAddress, newAddress);

    }


}
