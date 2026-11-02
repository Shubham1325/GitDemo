package Automation.tests;
import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import base.BaseTestUsingTestng;
import pageobjects.LoginPage;
import pageobjects.WelcomePage;
import utils.ScreenshotUtils;
@Listeners(listeners.Listeners.class)
public class Tests extends BaseTestUsingTestng
{
	@Test
	public void verifyHomePage() throws IOException {
	    String actualTitle = driver.getTitle();
	    ScreenshotUtils.captureScreenshot(driver, "HomePage");
	    Assert.assertEquals(
	        actualTitle,
	        "Remo Web Shop",
	        "Home page title does not match"
	    );
	}
	
	@Test
	public void verifyValidLogin() {
	    LoginPage login = new LoginPage(driver);
	    login.loginToApplication(
	        prop.getProperty("username"),
	        prop.getProperty("password")
	    );
	    // Verify successful login
	    Assert.assertTrue(
	        driver.getPageSource().contains("Log out"),"Login failed"
	    );
	}
	
	@Test(groups = "categoryTests", retryAnalyzer = utils.Retry.class)
	public void verifyBooksCategory() {
		System.out.println("verifyBooksCategory() test method is executing");
	    WelcomePage welcome = new WelcomePage(driver);
	    welcome.clickBooks();
	    Assert.assertTrue(
	        driver.getCurrentUrl().toLowerCase().contains("/books"),
	        "Books category page did not open"
	    );
	}
	
	@Test(groups = "categoryTests")
	public void verifyElectronicsCategory() {
		System.out.println("verifyElectronicsCategory() test method is executing");
	    WelcomePage welcome = new WelcomePage(driver);
	    welcome.clickElectronics();
	    Assert.assertTrue(
	    		driver.getCurrentUrl().toLowerCase().contains("/electronics"),
	        "Electronics category page did not open"
	    );
	}
}
