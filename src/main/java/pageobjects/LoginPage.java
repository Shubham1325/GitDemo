package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractcomponents.AbstractComponents;
public class LoginPage extends AbstractComponents
{
	    @FindBy(id = "Email")
	    WebElement email;

	    @FindBy(id = "Password")
	    WebElement password;

	    @FindBy(xpath = "//input[@value='Log in']")
	    WebElement loginButton;
	    
	    @FindBy(xpath = "//a[@class='ico-login']")
	    WebElement loginLink;
	    
	    public LoginPage(WebDriver driver) 
	    {
	        super(driver);
	        PageFactory.initElements(driver, this);
	    }

	    public void enterEmail(String userEmail) {
	        email.sendKeys(userEmail);
	    }

	    public void enterPassword(String userPassword) {
	        password.sendKeys(userPassword);
	    }

	    public void clickLogin() {
	        loginButton.click();
	    }
	    
	    public void openLogin(){
	    	waitForElementToBeClickable(loginLink).click();
	    }
	    
	    public void loginToApplication(String userEmail, String userPassword) {
	    	openLogin();
	        enterEmail(userEmail);
	        enterPassword(userPassword);
	        clickLogin();
	    }
}
