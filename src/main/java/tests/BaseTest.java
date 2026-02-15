package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.io.FileUtils;
import org.junit.*;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import static org.openqa.selenium.devtools.v140.page.Page.captureScreenshot;

public class BaseTest {
    protected static WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeClass
    public static void setUpReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("extent-report.html");
        spark.config().setReportName("דוח בדיקות אוטומציה - ביטוח לאומי");
        spark.config().setDocumentTitle("תוצאות בדיקה");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Student");
        extent.setSystemInfo("Environment", "Production");
    }

    @Before
    public void setUp() {
        // אתחול הדרייבר לפני כל טסט
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.btl.gov.il/");
    }

    @AfterClass
    public static void tearDownReport() {
        if (extent != null) {
            extent.flush();
        }
    }

    @Rule
    public TestWatcher watchman = new TestWatcher() {

        @Override
        protected void starting(Description description) {
            // יצירת טסט חדש בדוח עם שם הפונקציה
            test = extent.createTest(description.getMethodName());
            test.info("הבדיקה התחילה...");
        }
        @Override
        protected void succeeded(Description description) {
            test.log(Status.PASS, "הבדיקה עברה בהצלחה!");
        }

        @Override
        protected void failed(Throwable e, Description description) {
            test.log(Status.FAIL, "הבדיקה נכשלה: " + e.getMessage());

            try {
                String screenshotPath = captureScreenshot(description.getMethodName());
                test.fail("צילום מסך של הכישלון:",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (Exception ex) {
                test.warning("לא ניתן היה לצלם מסך: " + ex.getMessage());
            }
        }

        @Override
        protected void finished(Description description) {
            if (driver != null) {
                driver.quit(); // סוגרים את הדפדפן כאן
            }
        }
    };

    public String captureScreenshot(String testName) {
        String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // שימוש בנתיב יחסי כדי שהדוח יעבוד גם במחשבים אחרים
        String destination = "screenshots/" + testName + "_" + dateName + ".png";
        File finalDestination = new File(System.getProperty("user.dir") + "/" + destination);

        try {
            FileUtils.copyFile(source, finalDestination);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return destination;
    }

}



