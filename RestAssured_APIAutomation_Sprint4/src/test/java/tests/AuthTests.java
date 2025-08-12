package tests;

import base.TestBase;
import org.testng.annotations.Test;
import utils.TokenManager;

import static org.testng.Assert.*;

public class AuthTests extends TestBase {

    @Test
    public void testGetAccessToken() {
        // Retrieve the access token using the TokenManager utility
        String token = TokenManager.getAccessToken();

        // Log the length of the access token or indicate if it is null
        getTest().info("Access token length is: " + (token == null ? "null" : token.length()));

        // Assert that the access token is not null
        assertNotNull(token, "Access token should not be null");
    }
}