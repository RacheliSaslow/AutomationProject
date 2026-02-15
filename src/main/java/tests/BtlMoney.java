package tests;

import org.example.CalculatorPage;
import org.example.HomePage;
import org.example.InsuranceInfoPage;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

public class BtlMoney extends BtlSanityTest {

    @Test
    public void testInsuranceCalculatorNavigation(){
        HomePage homePage = new HomePage(driver);
        homePage.enterSite();

        homePage.navigateToNationalInsurance();

        InsuranceInfoPage infoPage = new InsuranceInfoPage(driver);
        String actualTitle = infoPage.getPageTitle();

        Assert.assertTrue("הכותרת לא תואמת!",actualTitle.contains("דמי ביטוח לאומי"));
        infoPage.enterCalculator();
        CalculatorPage calcPage = new CalculatorPage(driver);
        String calcTitle = calcPage.getCalculatorTitle();
        String expectedCalcTitle = "חישוב דמי ביטוח עבור עצמאי, תלמיד, שוהה בחוץ לארץ ומי שלא עובד";
        Assert.assertTrue("כותרת המחשבון שגויה!",calcTitle.contains("חישוב דמי ביטוח"));
    }
    public void printPageSource() {
        System.out.println(driver.getPageSource());
    }


    @Test
    public void testYeshivaStudentCalculation(){
        HomePage homePage = new HomePage(driver);
        homePage.enterSite();
        homePage.navigateToNationalInsurance();
        InsuranceInfoPage infoPage = new InsuranceInfoPage(driver);
        infoPage.enterCalculator();
        CalculatorPage calcPage = new CalculatorPage(driver);
        calcPage.selectStudentCategory();
        calcPage.selectStatus();
        calcPage.enterRandomBirthDate();
        calcPage.clickContinue();
        calcPage.selectDisabilityNo();
        calcPage.clickContinueStepTwo();
        String ni = calcPage.getNationalInsuranceAmount();
        String health = calcPage.getHealthInsuranceAmount();
        String total = calcPage.getTotalAmount();
        System.out.println("ביטוח לאומי: " + ni);
        System.out.println("ביטוח בריאות: " + health);
        System.out.println("סה\"כ: " + total);
        Assert.assertEquals("National Insurance amount is incorrect", "דמי ביטוח לאומי: 48 ש\"ח.",ni );
        Assert.assertEquals("Health Insurance amount is incorrect", "דמי ביטוח בריאות: 123.00 ש\"ח.",health );
        Assert.assertEquals("Total amount is incorrect", "סך הכל דמי ביטוח לחודש: 171 ש\"ח.",total);
    }
}
