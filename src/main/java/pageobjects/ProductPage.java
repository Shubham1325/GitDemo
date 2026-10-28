package pageobjects;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import abstractcomponents.AbstractComponents;
public class ProductPage extends AbstractComponents
{
	    @FindBy(xpath = "//input[@value='Add to cart']")
	    WebElement addToCartButton;

	    public ProductPage(WebDriver driver)
	    {
	        super(driver);
	        PageFactory.initElements(driver, this);
	    }

	    public void clickAddToCart()
	    {
	       waitForElementToBeClickable(addToCartButton).click();
	    }
}
