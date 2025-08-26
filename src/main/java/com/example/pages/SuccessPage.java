package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SuccessPage extends BasePage {
    
    @FindBy(xpath = "//h1")
    private WebElement successMessage;

    @FindBy(linkText = "Log out")
    private WebElement logoutButton;


    public SuccessPage(WebDriver driver) {
        super(driver);
    }
    
    public String getSuccessMessage() {
        return successMessage.getText();
    }
    
    public boolean isAt() {
        return driver.getCurrentUrl().contains("/logged-in-successfully/");
    }


    public boolean logoutButtonPresence() {

        System.out.println(logoutButton.getText());
        return logoutButton.isDisplayed();

    }
}
