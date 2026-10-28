package base;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class BaseTest 
{
    public static WebDriver driver;
    public static Properties prop=new Properties();
    public FileInputStream fis =null;
    	
    // Launch browser
    public void initializeBrowser() throws IOException {
    	fis = new FileInputStream(
    		    System.getProperty("user.dir")+"\\resources\\GlobalData.properties");
    	prop.load(fis);
    	if(prop.getProperty("browser").equalsIgnoreCase("chrome"))
    	{
    		driver = new ChromeDriver();
    	}
		else if (prop.getProperty("browser").equalsIgnoreCase("firefox")) 
		{
			driver = new FirefoxDriver();
		} else 
    	{
			driver=null;
    	}
        driver.manage().window().maximize();
    }

    // Open application URL
    public void launchApplication() {
        driver.get(prop.getProperty("url"));
    }

    // Close browser
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
