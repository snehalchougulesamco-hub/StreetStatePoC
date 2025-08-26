package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
    
    @FindBy(className = "post-title")
    private WebElement pageTitle;
    
    @FindBy(linkText = "Log out")
    private WebElement logoutButton;
    
    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public String getPageTitle() {
        return pageTitle.getText();
    }
    
    public boolean isLogoutButtonDisplayed() {
        return logoutButton.isDisplayed();
    }
    
    public void clickLogout() {
        logoutButton.click();
    }
}
