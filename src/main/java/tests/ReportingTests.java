package tests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

public class ReportingTests extends BaseTest{

    @Test
    public void testNavigationToUnemployment() {
        test.info("מנווט לקטגוריית אבטלה..."); // רישום לדוח

        driver.findElement(By.linkText("קצבאות והטבות")).click();
        driver.findElement(By.partialLinkText("אבטלה")).click();

        String currentUrl = driver.getCurrentUrl();
        test.info("כתובת הנוכחית: " + currentUrl);

        Assert.assertTrue("לא הגענו לדף אבטלה", currentUrl.contains("Avtala"));
    }

    @Test
    public void testFailureScreenshotExample() {
        test.info("מנסה לבדוק כותרת שגויה בכוונה...");

        // ניווט סתמי
        driver.findElement(By.linkText("קצבאות והטבות")).click();

        // בדיקה שתיכשל בוודאות כדי לייצר צילום מסך
        String pageTitle = driver.getTitle();
        Assert.assertEquals("כותרת לא נכונה", "דף הבית של גוגל", pageTitle);
    }
}
