package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PracticePage extends BasePage {
    
    @FindBy(linkText = "Test Login Page")
    private WebElement testLoginPageLink;
    
    @FindBy(linkText = "Test Exceptions")
    private WebElement testExceptionsLink;
    
    public PracticePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToPracticePage() {
        driver.get("https://practicetestautomation.com/practice/");
    }
    
    public void clickTestLoginPage() {
        testLoginPageLink.click();
    }
    
    public void clickTestExceptions() {
        testExceptionsLink.click();
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
}
