//package com.example.pages;

import com.example.pages.LoginPage;
import com.example.pages.SuccessPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {
        // Navigate to login page and perform login
        loginPage.navigateToLoginPage();
        SuccessPage successPage = loginPage.login("student", "Password123");

        // Validate successful login
        Assert.assertTrue(successPage.isAt(), "Login was not successful");
        Assert.assertTrue(successPage.getSuccessMessage().contains("Logged In Successfully"), 
            "Success message not displayed");

        Assert.assertTrue(successPage.logoutButtonPresence(),"Logout button is not present");

    }

    @Test
    public void testInvalidUsername() {
        // Navigate to login page
        loginPage.navigateToLoginPage();
        
        // Enter invalid username and valid password
        loginPage.enterUsername("incorrectUser");
        loginPage.enterPassword("Password123");
        loginPage.clickLoginButton();
        String expectedMessage = loginPage.getErrorMessage();
        Assert.assertEquals(expectedMessage, "Your username is invalid!",
                "Incorrect error message for invalid username");
    }
    
    @Test
    public void testInvalidPassword() {
        // Navigate to login page
        loginPage.navigateToLoginPage();
        
        // Enter valid username and invalid password
        loginPage.enterUsername("student");
        loginPage.enterPassword("incorrectPassword");
        loginPage.clickLoginButton();
        
        // Verify error message is displayed and has correct text
        String expectedMessage = loginPage.getErrorMessage();
        Assert.assertEquals(expectedMessage, "Your password is invalid!",
                "Incorrect error message for invalid password");

    }
    
@AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
