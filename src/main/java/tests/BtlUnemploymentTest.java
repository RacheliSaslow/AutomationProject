package tests;

import org.example.HomePage;
import org.example.UnemploymentCalcPage;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BtlUnemploymentTest extends BtlSanityTest{
    @Test
    public void testUnemploymentCalculator() {
        HomePage homePage = new HomePage(driver);
        homePage.enterSite();

        homePage.navigateToCategory("קצבאות והטבות");
        homePage.navigateToSubCategory("אבטלה");
        driver.findElement(By.linkText("למחשבוני דמי אבטלה")).click();
        driver.findElement(By.linkText("חישוב דמי אבטלה")).click();

        UnemploymentCalcPage calcPage = new UnemploymentCalcPage(driver);
        LocalDate oneMonthAgo = LocalDate.now().minusMonths(1);
        String formattedDate = oneMonthAgo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        calcPage.fillStopWorkDate(formattedDate);
        calcPage.selectAgeOver28();
        calcPage.clickContinue();
        calcPage.fillSalaries("10000");
        calcPage.clickContinueTwo();
        Assert.assertTrue("דף התוצאות לא הוצג", calcPage.isResultsPageDisplayed());

        Assert.assertTrue("חסרים נתונים בתוצאות החישוב (שכר יומי/חודשי)",
                calcPage.verifyResultFieldsExist());
    }
}
