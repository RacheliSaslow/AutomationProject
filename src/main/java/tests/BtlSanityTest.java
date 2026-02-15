package tests;
import org.example.BtlBasePage;
import org.example.BtlMenu;
import org.example.HomePage;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class BtlSanityTest {
    static WebDriver driver;
    static HomePage homePage;

    @BeforeClass
    public static void setup() {
        System.setProperty("web driver.chrome.driver", "C:/project/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.btl.gov.il/Pages/default.aspx");
        homePage = new HomePage(driver);
    }
    @Test
    public void testBtlNavigationAndSearch(){
        homePage.clickMainMenu(BtlMenu.Allowances_and_Benefits);
        homePage.clickSubMenu("ctl00_Topmneu_BenefitsHyperLink");
        homePage.performSearch("דמי אבטלה");
    }
    @AfterClass
    public static void tearDown(){
        if(driver != null){
            driver.quit();
        }
    }
}