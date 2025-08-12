package tests;

import base.TestBase;
import org.testng.annotations.Test;
import utils.JsonReader;
import utils.TokenManager;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class AddPassengerTests extends TestBase {

    @Test
    public void testAddPassengerPositiveCase1() {
    	
        Map<String, Object> payload = JsonReader.loadJsonAsMap("testdata/addPassenger_positive.json");
        getTest().info("Adding passenger with valid input");
        given()
                .auth().oauth2(TokenManager.getAccessToken()) // Authenticate using OAuth2
                .contentType(ContentType.URLENC) // Set content type to URL-encoded
                .formParams((Map)payload.get("user1")) // Add form parameters from the payload
                .when()
                .post("/addPassenger") // Send POST request to the endpoint
                .then()
                .statusCode(200) // Validate the response status code
                .body(containsString("passengerId")); // Check for "passengerId" in the response
        getTest().pass("Adding passenger positive testcase1 validated"); // Log test success
    }

    @Test
    public void testAddPassengerPositiveCase2() {
        // Load the payload for user2 from the JSON file
        Map<String, Object> payload = JsonReader.loadJsonAsMap("testdata/addPassenger_positive.json");
        getTest().info("Adding passenger with valid input");
        given()
                .auth().oauth2(TokenManager.getAccessToken()) // Authenticate using OAuth2
                .contentType(ContentType.URLENC) // Set content type to URL-encoded
                .formParams((Map)payload.get("user2")) // Add form parameters from the payload
                .when()
                .post("/addPassenger") // Send POST request to the endpoint
                .then()
                .statusCode(200) // Validate the response status code
                .body(containsString("passengerId")); // Check for "passengerId" in the response
        getTest().pass("Adding passenger positive testcase2 validated"); // Log test success
    }

    @Test(priority = 1)
    public void testAddPassengerNegativeCase() {
    	
        Map<String, Object> payload = JsonReader.loadJsonAsMap("testdata/addPassenger_negative.json");
        getTest().info("Adding passenger with invvalid input");
        given()
                .auth().oauth2(TokenManager.getAccessToken()) // Authenticate using OAuth2
                .contentType(ContentType.URLENC) // Set content type to URL-encoded
                .formParams((Map)payload.get("user")) // Add form parameters from the payload
                .when()
                .post("/addPassenger") // Send POST request to the endpoint
                .then()
                .statusCode(anyOf(equalTo(400), equalTo(422))); // Validate the response status code
        getTest().pass("Adding passenger negative testcase validated"); // Log test success
    }
}
