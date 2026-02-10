package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class UnemploymentCalcPage {
    WebDriver driver;
    WebDriverWait wait;

    public UnemploymentCalcPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By dateInput = By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_DynDatePicker_PiturimDate_Date");
    By ageRadioButtonOver28 = By.xpath("//*[@id=\"ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_rdb_age_1_lbl\"]");
    By continueButton = By.xpath("//*[@id=\"ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StartNavigationTemplateContainerID_StartNextButton\"]");
    By continueButtonTwo = By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StepNavigationTemplateContainerID_StepNextButton");
    By salaryInputs = By.xpath("//table//tbody//tr//td//input[@type='text']");

    By resultAverageDailyWage = By.xpath("//*[contains(text(),'שכר יומי ממוצע')]");
    By resultDailyBenefit = By.xpath("//*[contains(text(),'דמי אבטלה ליום')]");
    By resultMonthlyBenefit = By.xpath("//*[contains(text(),'דמי אבטלה לחודש')]");
    By resultsArea = By.cssSelector("div.CalcResult.ResultText");

    public void fillStopWorkDate(String date) {
        WebElement dateField = driver.findElement(dateInput);
        dateField.clear();
        dateField.sendKeys(date);
    }

    public void selectAgeOver28() {
        driver.findElement(ageRadioButtonOver28).click();
    }

    public void clickContinue() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        btn.click();
    }
    public void clickContinueTwo(){
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(continueButtonTwo));
        btn.click();
    }

    public void fillSalaries(String amount) {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(salaryInputs, 0));
        List<WebElement> salaries = driver.findElements(salaryInputs);
        for (WebElement field : salaries) {
            if (field.isDisplayed() && field.isEnabled()) {
                field.clear();
                field.sendKeys(amount);
            }
        }
    }

    public boolean isResultsPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(resultsArea));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyResultFieldsExist() {
        String pageSource = driver.getPageSource();
        return pageSource.contains("שכר יומי ממוצע") || pageSource.contains("דמי אבטלה ליום");
    }
}
