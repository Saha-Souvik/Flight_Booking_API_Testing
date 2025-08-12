package tests;

import base.TestBase;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeletePassengerTests extends TestBase {

    @Test
    public void testDeletePassengerPositiveCase() {
        // Log the action of deleting a passenger with ID 11
        getTest().info("Deleting passenger id=11");
        given()
                .accept("application/json") // Specify the expected response format
                .when()
                .delete("/deletePassengerById/11") // Send DELETE request to the endpoint
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(204))); // Validate the response status code
        getTest().pass("delete passenger positive testcase validated"); // Log test success
    }

    @Test
    public void testDeletePassengerNegativeCase() {
        // Log the action of attempting to delete a non-existent passenger with ID 99999
        getTest().info("Deleting non-existent passenger id=99999");
        given()
                .accept("application/json") // Specify the expected response format
                .when()
                .delete("/deletePassengerById/99999") // Send DELETE request to the endpoint
                .then()
                .statusCode(anyOf(equalTo(404), equalTo(204))); // Validate the response status code
        getTest().pass("delete passenger negative testcase validated"); // Log test success
    }
}