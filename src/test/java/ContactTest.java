import com.example.pages.ContactPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ContactTest {
    private WebDriver driver;
    private ContactPage contactPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        contactPage = new ContactPage(driver);
    }

    @Test
    public void testContactPageLoads() {
        contactPage.navigateToContactPage();
        Assert.assertEquals(contactPage.getPageTitle(), "Contact | Practice Test Automation | Selenium WebDriver",
            "Contact page title is incorrect");
    }

    @Test
    public void testContactFormSubmission() {
        contactPage.navigateToContactPage();
        contactPage.submitContactForm(
                "Test first",
                "Test Last",
                "test@example.com",
                "This is a test message");

//        String response = contactPage.getResponseMessage();
//        Assert.assertEquals(response,"Google reCAPTCHA verification failed, please try again later.", "not matching...");
//
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
