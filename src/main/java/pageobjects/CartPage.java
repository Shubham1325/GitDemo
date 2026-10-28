package pageobjects;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import abstractcomponents.AbstractComponents;
public class CartPage extends AbstractComponents
{
    @FindBy(xpath = "//span[text()='Shopping cart']")
    WebElement cartButton;

    @FindBy(xpath = "//button[normalize-space()='Checkout']")
    WebElement checkoutButton;
    
    @FindBy(xpath = "//button[@role='button']")
    WebElement termsPopupClose;

    @FindBy(xpath = "//input[@id='termsofservice']")
    WebElement termsCheckbox;
    
    public CartPage(WebDriver driver) 
    {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    public void openCart() 
    {
    	waitForElementToBeClickable(cartButton).click();
    }

    public void clickCheckout() 
    {
    	scrollToElement(checkoutButton);
    	waitForElementToBeClickable(termsCheckbox).click();
    	waitForElementToBeClickable(checkoutButton).click();
    }
}