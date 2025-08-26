import com.example.pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PracticeTest {
    private WebDriver driver;
    private PracticePage practicePage;
    private LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        practicePage = new PracticePage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testPracticePageNavigation() {
        practicePage.navigateToPracticePage();
        Assert.assertEquals(practicePage.getPageTitle(), "Practice | Practice Test Automation", 
            "Practice page title is incorrect");
    }

    @Test
    public void testLoginPageLink() {
        practicePage.navigateToPracticePage();
        practicePage.clickTestLoginPage();
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), 
            "Login form should be displayed after clicking Test Login Page link");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
