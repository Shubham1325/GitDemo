package utils;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.google.common.io.Files;
public class ScreenshotUtils
{
	 public static String captureScreenshot(WebDriver driver, String testName) throws IOException 
	 {

	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src=ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File(System.getProperty("user.dir")+"//failedscreenshots//"+testName + ".png");
	        Files.copy(src, dest);
	        return dest.getAbsolutePath();
	    }
}
