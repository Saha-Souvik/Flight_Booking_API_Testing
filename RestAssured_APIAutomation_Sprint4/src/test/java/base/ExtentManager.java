package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import utils.ConfigFileReader;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {
    private static ExtentReports extent;

    public synchronized static ExtentReports getInstance() {
        if (extent == null) {
            // Create report directory if not exists
            String reportDirc = ConfigFileReader.get("reportDir");
            new File(reportDirc).mkdirs();

            String filePath = reportDirc + File.separator + "FlightBookingAPI_Report.html";

            // Use ExtentSparkReporter
            ExtentSparkReporter spark = new ExtentSparkReporter(filePath);
            spark.config().setDocumentTitle("FlightBooking API Automation Report");
            spark.config().setReportName("FlightBooking API Test Results");
            spark.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            // Add system info
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Souvik Saha");
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }
        return extent;
    }
}