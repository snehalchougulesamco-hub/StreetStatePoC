import com.example.pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomeTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testSuccessfulLoginAndHomePageLoads() {
        // Navigate to login page
        loginPage.navigateToLoginPage();
        
        // Login with valid credentials
        loginPage.enterUsername("student");
        loginPage.enterPassword("Password123");
        homePage = new HomePage(driver);
        loginPage.clickLoginButton();
        
        // Verify Home page loads correctly
        Assert.assertTrue(homePage.isLogoutButtonDisplayed(), "Logout button should be displayed on Home page");
        Assert.assertEquals(homePage.getPageTitle(), "Logged In Successfully",
            "Home page title is incorrect");
    }
    
    @AfterClass
    public void tearDown() {
        // Logout and close browser
        if (homePage != null) {
            homePage.clickLogout();
        }
        if (driver != null) {
            driver.quit();
        }
    }
}
