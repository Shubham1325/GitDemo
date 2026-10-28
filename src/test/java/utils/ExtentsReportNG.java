package utils;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class ExtentsReportNG 
{
	public static ExtentReports getReportObject(String testName) {
		Date date = new Date();
		String dateString = date.toString().replace(":", "_").replace(" ", "_");
        String path = System.getProperty("user.dir")
                + "/reports/"+testName+dateString+".html";
        ExtentSparkReporter reporter =
                new ExtentSparkReporter(path);
        reporter.config().setReportName("Automation Test Results");
        reporter.config().setDocumentTitle("Test Report");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Shubham");
        return extent;
    }
}
