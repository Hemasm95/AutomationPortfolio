package com.tests;

import com.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {
        // Initialize the Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Perform Actions
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Validation (Assertion)
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"), "Login failed! User not redirected.");
        System.out.println("Login Test Passed!");
    }
}