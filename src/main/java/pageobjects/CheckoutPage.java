package pageobjects;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import abstractcomponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents
{
    @FindBy(xpath = "//input[@value='Confirm']")
    WebElement confirmButton;

    
    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    
	public void clickContinue()
	{
		List<WebElement> buttons =
		        driver.findElements(By.xpath("//input[@value='Continue']"));

		    for (int i = 0; i < buttons.size(); i++) {
		        waitForElementToBeClickable(buttons.get(i)).click();
		    }
		//waitForElementToBeClickable(continueButton).click();
	}

    public void clickConfirm() {
    	scrollToElement(confirmButton);
    	waitForElementToBeClickable(confirmButton).click();
    }
}
