package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CoursesPage extends BasePage {
    
    @FindBy(className = "wp-block-heading")
    private List<WebElement> courseTitlesField;
    

    public CoursesPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToCoursesPage() {
        driver.get("https://practicetestautomation.com/courses/");
    }
    
    public int getNumberOfCourses() {
        return courseTitlesField.size();
    }
    
    public boolean isCourseDisplayed(String courseName) {
        return courseTitlesField.stream()
                         .anyMatch(title -> title.getText().contains(courseName));
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
}
