package listeners;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import base.BaseTestUsingTestng;
import utils.ExtentsReportNG;
import utils.ScreenshotUtils;
public class Listeners extends BaseTestUsingTestng implements ITestListener
{
	ExtentReports extent;
	ExtentTest test;

	@Override
	public void onStart(ITestContext context)
	{
		String suiteName = context.getSuite().getName();
		extent = ExtentsReportNG.getReportObject(suiteName);
	}
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.INFO, result.getName() + " test started");	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("Test Passed");
		test.log(Status.INFO, result.getName() + " test passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.fail(result.getThrowable());
		test.log(Status.INFO, result.getName() + " test failed");
		BaseTestUsingTestng testClass =
				(BaseTestUsingTestng) result.getInstance();

		try {
			String dest=ScreenshotUtils.captureScreenshot(testClass.driver,result.getName());
			test.addScreenCaptureFromPath(dest);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onFinish(org.testng.ITestContext context) {
		extent.flush();
	}


	@Override
	public void onTestSkipped(ITestResult result) {
		test.skip("Test skipped / retrying");
		test.log(Status.INFO,result.getName() + " test skipped");
	}
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

}
