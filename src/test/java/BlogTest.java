import com.example.pages.BlogPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BlogTest {
    private WebDriver driver;
    private BlogPage blogPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        blogPage = new BlogPage(driver);
    }

    @Test
    public void testBlogPageLoads() {
        blogPage.navigateToBlogPage();
        Assert.assertEquals(blogPage.getPageTitle(), "Blog | Practice Test Automation", 
            "Blog page title is incorrect");
    }

    @Test
    public void testBlogPostsExist() {
        blogPage.navigateToBlogPage();
        int postCount = blogPage.getNumberOfBlogPosts();
        Assert.assertTrue(postCount > 0, "Blog should have at least one post");
    }

    @Test
    public void testBlogPostContent() {
        blogPage.navigateToBlogPage();
        boolean hasWelcomePost = blogPage.isBlogPostPresent("Unlock");
        Assert.assertTrue(hasWelcomePost, "Welcome post should be present on the blog");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
