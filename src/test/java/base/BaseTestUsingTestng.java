//This is Base Test Using Testng class
package base;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
public class BaseTestUsingTestng 
{
	public WebDriver driver;
    public static Properties prop = new Properties();
    public FileInputStream fis = null;

    // Launch browser and load properties
    @BeforeMethod(alwaysRun = true)
    public void initializeBrowser() throws IOException {

        fis = new FileInputStream(
                System.getProperty("user.dir")
                + "\\resources\\GlobalData.properties");

        prop.load(fis);

        if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if (prop.getProperty("browser").equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else {
            throw new IllegalArgumentException(
                    "Unsupported browser: " + prop.getProperty("browser"));
        }

        driver.manage().window().maximize();

        // Open application URL
        driver.get(prop.getProperty("url"));
    }

    // Close browser after each test
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
