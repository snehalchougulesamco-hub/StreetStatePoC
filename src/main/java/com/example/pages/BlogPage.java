package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class BlogPage extends BasePage {
    
    @FindBy(className = "post-title")
    private List<WebElement> blogPostTitles;
    

    public BlogPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    public void navigateToBlogPage() {
        driver.get("https://practicetestautomation.com/blog/");
    }
    
    public int getNumberOfBlogPosts() {
        System.out.println("Size of Titles: " + blogPostTitles.size());
        return blogPostTitles.size();
    }
    
    public boolean isBlogPostPresent(String postTitle) {
        System.out.println("List of Titles: " + blogPostTitles);
        return blogPostTitles.stream()
                           .anyMatch(title -> title.getText().contains(postTitle));
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
}
