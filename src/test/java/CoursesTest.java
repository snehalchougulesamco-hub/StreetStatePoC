import com.example.pages.CoursesPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CoursesTest {
    private WebDriver driver;
    private CoursesPage coursesPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        coursesPage = new CoursesPage(driver);
    }

    @Test
    public void testCoursesPageLoads() {
        coursesPage.navigateToCoursesPage();
        Assert.assertEquals(coursesPage.getPageTitle(), "Courses | Practice Test Automation", 
            "Courses page title is incorrect");
    }

    @Test
    public void testCoursesListNotEmpty() {
        coursesPage.navigateToCoursesPage();
        int courseCount = coursesPage.getNumberOfCourses();
        Assert.assertTrue(courseCount > 0, "Courses list should not be empty");
    }

    @Test
    public void testCourseContent() {
        coursesPage.navigateToCoursesPage();
        boolean hasSeleniumCourse = coursesPage.isCourseDisplayed("Selenium");
        Assert.assertTrue(hasSeleniumCourse, "Selenium course should be available");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
