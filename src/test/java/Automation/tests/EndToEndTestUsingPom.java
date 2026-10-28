package Automation.tests;
import java.awt.AWTException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseTest;
import pageobjects.*;
public class EndToEndTestUsingPom extends BaseTest
{
	public static void main(String[] args) throws Exception 
	{
		BaseTest baseTest = new BaseTest();
		baseTest.initializeBrowser();
		
		baseTest.launchApplication();

		// 1. Login page
		LoginPage login = new LoginPage(driver);
		login.loginToApplication(prop.getProperty("username"), prop.getProperty("password"));
		
		//2.Welcome Page
		WelcomePage welcome = new WelcomePage(driver);
		welcome.selectProduct(prop.getProperty("productName"));
		
		// 2. Product page
		ProductPage product = new ProductPage(driver);
		product.clickAddToCart();

		// 3. Cart page
		CartPage cart = new CartPage(driver);
		cart.openCart();
		cart.clickCheckout();

		// 4. Checkout page
		CheckoutPage checkout = new CheckoutPage(driver);
		checkout.clickContinue();
		checkout.clickConfirm();		
	}
}
