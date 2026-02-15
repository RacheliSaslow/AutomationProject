package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class CalculatorPage extends BtlBasePage{
    public CalculatorPage(WebDriver driver){
        super(driver);
    }
    private By getStudentSelect = By.xpath("//label[contains(text(), 'תלמיד ישיבה')]");
    private By statusSelect = By.xpath("//label[contains(text(), 'זכר')]");
    private By birthDateInput = By.xpath("//input[contains(@id, 'BirthDate_Date')]");
    private By continueBtn = By.xpath("//input[@value='המשך']");

    private By stepTwoIndicator = By.xpath("//legend[contains(text(), 'נכות')]");
    private By continueBtnStepTwo = By.id("ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_StepNavigationTemplateContainerID_StepNextButton");
    private By disabilityNoRadio = By.xpath("//legend[contains(text(), 'נכות')]/..//label[contains(text(), 'לא')]");
    private By summaryHeader = By.xpath("//h3[contains(text(), 'תוצאת החישוב')]");
    private By niAmountLabel = By.xpath("//li[contains(text(), 'דמי ביטוח לאומי')]");
    private By healthAmountLabel = By.xpath("//li[contains(text(), 'דמי ביטוח בריאות')]");
    private By totalAmountLabel = By.xpath("//li[contains(text(), 'סך הכל')]");

    public void selectStudentCategory() {
        Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(getStudentSelect))).click();
    }

    public void selectStatus() {
        Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(statusSelect))).click();
    }

    public String getCalculatorTitle(){
        WebElement title = driver.findElement(By.tagName("h1"));
        return title.getText();
    }

    public void enterRandomBirthDate(){
        long minDay = LocalDate.now().minusYears(70).toEpochDay();
        long maxDay = LocalDate.now().minusYears(18).minusDays(1).toEpochDay();
        long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay);
        LocalDate randomBirthDate = LocalDate.ofEpochDay(randomDay);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = randomBirthDate.format(formatter);

        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(birthDateInput));
        assert dateField != null;
        dateField.click();
        dateField.clear();
        dateField.sendKeys(formattedDate);
    }
    public void clickContinue() {
        Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(continueBtn))).click();
    }

    public void fillFirstStep() {
        selectStudentCategory();
        selectStatus();
        enterRandomBirthDate();
        clickContinue();
    }
    public boolean isStepTwoDisplayed() {
        try {
            return driver.findElement(stepTwoIndicator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void selectDisabilityNo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(stepTwoIndicator));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(disabilityNoRadio));
        assert element != null;
        element.click();
    }
    public void clickContinueStepTwo() {
        driver.findElement(continueBtnStepTwo).click();
    }

    public boolean isSummaryPageDisplayed() {
        try {
            return Objects.requireNonNull(wait.until(ExpectedConditions.visibilityOfElementLocated(summaryHeader))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public String getNationalInsuranceAmount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(niAmountLabel));
        assert element != null;
        return element.getText();
    }
    public String getHealthInsuranceAmount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(healthAmountLabel));
        assert element != null;
        return element.getText();
    }
    public String getTotalAmount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmountLabel));
        assert element != null;
        return element.getText();
    }
}