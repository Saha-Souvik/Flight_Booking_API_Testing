package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TokenManager {

    public static String getAccessToken() {
 
        String authUrl = ConfigFileReader.get("authUrl");
        String clientId = ConfigFileReader.get("client_id");
        String clientSecret = ConfigFileReader.get("client_secret");

        Response res = RestAssured.given()
                .relaxedHTTPSValidation() // Allow relaxed HTTPS validation
                .contentType("application/x-www-form-urlencoded") // Set content type
                .formParam("grant_type", "client_credentials") // Specify grant type
                .formParam("client_id", clientId) // Add client ID
                .formParam("client_secret", clientSecret) // Add client secret
                .when()
                .post(authUrl) // Send POST request to the auth URL
                .then()
                .extract().response(); // Extract the response

        try {
            return res.jsonPath().getString("access_token");
        } catch (Exception e) {
            return null;
        }
    }
}