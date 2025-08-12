package tests;

import base.TestBase;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ViewPassengerTests extends TestBase {
	
    @Test
    public void testViewPassengerByIdPositiveCase() {
        // Log the action of viewing a passenger with ID 2
        getTest().info("Viewing passenger with id=2");
        given()
                .accept("application/json") // Specify the expected response format
                .when()
                .get("/viewPassengerById/2") // Send GET request to the endpoint
                .then()
                .statusCode(200) // Validate the response status code
                .body("passengerId", equalTo(2)); // Check that the passenger ID matches
        getTest().pass("viewPassengerById positive testcase validated"); // Log test success
    }

    @Test
    public void testViewPassengerByIdNegativeCase() {
        // Log the action of attempting to view a non-existent passenger with ID 99999
        getTest().info("Viewing passenger with id=99999 (should not exist)");
        given()
                .accept("application/json") // Specify the expected response format
                .when()
                .get("/viewPassengerById/99999") // Send GET request to the endpoint
                .then()
                .statusCode(anyOf(equalTo(404), equalTo(204))); // Validate the response status code
        getTest().pass("viewPassengerById negative testcase validated"); // Log test success
    }

    @Test
    public void testViewAllPassengerList() {
        // Log the action of viewing the full passenger list
        getTest().info("Viewing full passenger list");
        given()
                .accept("application/json") // Specify the expected response format
                .when()
                .get("/viewPassengerList") // Send GET request to the endpoint
                .then()
                .statusCode(200) // Validate the response status code
                .body("size()", greaterThan(0)); // Ensure the response contains at least one passenger
        getTest().pass("viewAllPassengerList testcase validated"); // Log test success
    }

    @Test
    public void testViewPassengerByNameMobile() {
        // Log the action of viewing a passenger by name and mobile number
        getTest().info("Viewing by name and mobile - Rakesh/1234567890");
        given()
                .accept("application/json") // Specify the expected response format
                .when()
                .get("/viewPassengerByNameMobile/Rakesh/1234567890") // Send GET request to the endpoint
                .then()
                .statusCode(200) // Validate the response status code
                .body("passengerName", equalTo("Rakesh")); // Check that the passenger name matches
        getTest().pass("viewPassengerByNameMobile testcase validated"); // Log test success
    }
}