package tests;

import net.bytebuddy.asm.Advice;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BtlSearchTest extends BtlSanityTest{
    @Test
    public void testSearch(){
        String searchText = "חישוב דמי לידה ליום";
        driver.get("https://www.btl.gov.il");
        WebElement searchBox = driver.findElement(By.id("TopQuestions"));
        searchBox.clear();
        searchBox.sendKeys(searchText);
        searchBox.sendKeys(Keys.ENTER);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("דמי לידה")));
        }
        catch (Exception e){
            System.out.println("התוצאות לא נטענו בזמן!");
        }

        String bodyText = driver.findElement(By.tagName("body")).getText();
        if(bodyText.contains(searchText)){
            System.out.println("הטקסט נמצא בהצלחה!");
        }
        else {
            System.out.println("הטקסט לא נמצא. הנה חלק מהטקסט שיש בדף: " + bodyText.substring(0, Math.min(bodyText.length(), 200)));
        }

        Assert.assertTrue("הטקסט שחיפשת לא נמצא בדף התוצאות!",bodyText.contains(searchText));
    }
}
