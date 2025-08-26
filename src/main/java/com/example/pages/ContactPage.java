package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ContactPage extends BasePage {
    
    @FindBy(className = "wpforms-field-name-first")
    private WebElement firstNameField;

    @FindBy(className = "wpforms-field-name-last")
    private WebElement lastNameField;
    
    @FindBy(id = "wpforms-161-field_1")
    private WebElement emailField;
    
    @FindBy(id = "wpforms-161-field_2")
    private WebElement messageField;

    @FindBy(id = "recaptcha-anchor")
    private WebElement captchaField;

    @FindBy(id = "wpforms-submit-161")
    private WebElement submitButton;
    
    @FindBy(className = "wpforms-error")
    private WebElement errorMessageField;
    
    public ContactPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToContactPage() {
        driver.get("https://practicetestautomation.com/contact/");
    }
    
    public void submitContactForm(String firstName, String lastName, String email, String message)  {

            firstNameField.sendKeys(firstName);
            lastNameField.sendKeys(lastName);
            emailField.sendKeys(email);
            messageField.sendKeys(message);
            submitButton.click();
            // Skip CAPTCHA in test environment if possible
            // If CAPTCHA is required, you'll need to handle it manually or use a service
            // submitButton.click(); // Uncomment this if you want to submit without CAPTCHA
            
            System.out.println("Form filled. Manual CAPTCHA completion may be required.");

    }
    
    public String getResponseMessage() {
        return errorMessageField.getText();
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
}
