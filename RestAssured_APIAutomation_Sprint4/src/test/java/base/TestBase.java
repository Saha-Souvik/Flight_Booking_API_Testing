package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.annotations.*;
import io.restassured.RestAssured;
import utils.ConfigFileReader;


public class TestBase {
    
    protected static ExtentReports extent;
    protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @BeforeSuite
    public void beforeSuite() {
        extent = ExtentManager.getInstance(); // Initialize ExtentReports
        String base = ConfigFileReader.get("baseUrl"); // Load base URL from configuration
        RestAssured.baseURI = base; // Set the base URI for RestAssured
    }

    @AfterSuite
    public void afterSuite() {
        if (extent != null) extent.flush(); // Ensure all logs are written to the report
    }

    protected ExtentTest getTest() {
        return test.get();
    }

    @BeforeMethod
    public void beforeMethod(java.lang.reflect.Method method) {
        test.set(extent.createTest(method.getName())); // Create a test entry in the report
    }

    @AfterMethod
    public void afterMethod(org.testng.ITestResult result) {
        if (result.getStatus() == org.testng.ITestResult.FAILURE) {
            getTest().fail(result.getThrowable()); // Log failure details
        } else if (result.getStatus() == org.testng.ITestResult.SUCCESS) {
            getTest().pass("Test passed"); // Log success message
        } else if (result.getStatus() == org.testng.ITestResult.SKIP) {
            getTest().skip("Test skipped"); // Log skipped message
        }
    }
}