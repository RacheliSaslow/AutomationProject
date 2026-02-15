package tests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.MessageFormat;
import java.time.Duration;
import java.util.List;

public class BtlBranchesTest extends BtlSanityTest {
    @Test
    public void testBranches(){
        driver.get("https://www.btl.gov.il");
        WebElement BranchesLink = driver.findElement(By.id("ctl00_Topmneu_BranchesHyperLink"));
        BranchesLink.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleContains("סניפים"));

        String expectedTitle = "סניפים וערוצי שירות";
        String actualTitle = driver.getTitle();
        System.out.println("הכותרת שנמצאה בדף היא:"+actualTitle);

        Assert.assertTrue("הכותרת לא תואמת! ציפינו לראות: "+expectedTitle,actualTitle.contains(expectedTitle));
    }

    @Test
    public void testBranch(){
        driver.get("https://www.btl.gov.il");
        driver.findElement(By.partialLinkText("סניפים")).click();

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        List<WebElement> branches = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.className("SnifName")));
        if(branches.isEmpty()){
            Assert.fail("לא נמצאו סניפים ברשימה!");
        }
        else{
            System.out.println("נמצאו " + branches.size() + " סניפים.");
            branches.get(0).click();
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));

        String pageSource = driver.getPageSource();
        boolean hesAddress = pageSource.contains("כתובת")||
                pageSource.contains("הגעה");
                Assert.assertTrue("לא נמצא מידע על כתובת בסניף!",hesAddress);

        boolean hasReception = pageSource.contains("קבלת קהל")||
                pageSource.contains("שעות פתיחה");
                Assert.assertTrue("לא נמצא מידע על קבלת קהל!", hasReception);

        boolean hasPhone = pageSource.contains("מענה טלפוני")||
                pageSource.contains("טלפון")||
                pageSource.contains("מוקד");
                Assert.assertTrue("לא נמצא מידע אודות מענה טלפוני",hasPhone);

        System.out.println("כל המידע הנדרש נמצא בהצלחה!");
    }
}
