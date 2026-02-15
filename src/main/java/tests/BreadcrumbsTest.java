package tests;

import org.example.BenefitsPage;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class BreadcrumbsTest {
    private WebDriver driver;
    private BenefitsPage benefitsPage;
    private String categoryLinkText;
    private String expectedBreadcrumbPart;
    public BreadcrumbsTest(String categoryLinkText, String expectedBreadcrumbPart) {
        this.categoryLinkText = categoryLinkText;
        this.expectedBreadcrumbPart = expectedBreadcrumbPart;
    }
    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                { "אזרח ותיק", "אזרח ותיק" },
                { "נכות", "נכות" },
                { "נפגעי עבודה", "נפגעי עבודה" },
                { "ילדים", "ילדים" },
                { "אבטלה", "אבטלה" }
        });
    }
    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.btl.gov.il/"); // כניסה לאתר הבית

        benefitsPage = new BenefitsPage(driver);
    }
    @Test
    public void testPageNavigationAndBreadcrumbs() {
        benefitsPage.navigateToBenefitsMainPage();

        System.out.println("Testing category: " + categoryLinkText);
        benefitsPage.clickCategory(categoryLinkText);

        String currentBreadcrumbs = benefitsPage.getBreadcrumbsText();
        System.out.println("Current Breadcrumbs: " + currentBreadcrumbs);

        Assert.assertTrue("Breadcrumbs does not contain expected text for: " + categoryLinkText,
                currentBreadcrumbs.contains(expectedBreadcrumbPart));
    }
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
