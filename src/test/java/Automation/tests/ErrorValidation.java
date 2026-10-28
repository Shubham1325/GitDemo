package Automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTestUsingTestng;
import pageobjects.LoginPage;

public class ErrorValidation extends BaseTestUsingTestng {

	 // 1. DataProvider method
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {
            {"invalid1@gmail.com", "wrong123"},
            {"invalid2@gmail.com", "wrong456"},
            {"invalid3@gmail.com", "wrong789"}
        };
    }
    
	 // Test 1: Invalid login credentials
    @Test(dataProvider = "loginData")
    public void verifyInvalidLogin(String email, String password) {

        LoginPage login = new LoginPage(driver);

        login.loginToApplication(
            email,
            password
        );

        Assert.assertTrue(
            driver.getPageSource().contains("Login was unsuccessful"),
            "Expected error message was not displayed"
        );
    }
}