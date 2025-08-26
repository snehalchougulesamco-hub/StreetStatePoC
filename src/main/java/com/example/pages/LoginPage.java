package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {
    
    @FindBy(id = "username")
    private WebElement usernameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(id = "submit")
    private WebElement loginButton;

    @FindBy(id = "error")
    private WebElement errorMessage;
    
    @FindBy(id = "form")
    private WebElement loginForm;

    
    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToLoginPage() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }
    
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }
    
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    public SuccessPage clickLoginButton() {
        loginButton.click();
        return new SuccessPage(driver);
    }
    
    public SuccessPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLoginButton();
    }
    
    public String getErrorMessage() {
        try {
            Thread.sleep(3000);
            return errorMessage.getText();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();  // Restore the interrupted status
            throw new RuntimeException("Thread was interrupted while waiting for error message", e);
        }
    }
    
    public boolean isLoginFormDisplayed() {
        try {
            return loginForm.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    

}
