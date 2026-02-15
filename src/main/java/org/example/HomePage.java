package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BtlBasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }
    public void enterSite(){
        driver.get("https://www.btl.gov.il");
        driver.manage().window().maximize();
    }
    public void navigateToNationalInsurance(){
        WebElement insuranceMenu = driver.findElement(By.partialLinkText("דמי ביטוח"));
        click(insuranceMenu);
        WebElement nationalInsuranceLink = driver.findElement(By.partialLinkText("דמי ביטוח לאומי"));
        click(nationalInsuranceLink);
    }
    public void navigateToCategory(String categoryName) {
        String xpathExpression = String.format("//a[contains(text(), '%s')]", categoryName);
        WebElement categoryLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathExpression)));
        categoryLink.click();
    }
    public void navigateToSubCategory(String subCategoryName) {
        String xpathExpression = String.format("//a[contains(text(), '%s')]", subCategoryName);
        WebElement subCategoryLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathExpression)));
        subCategoryLink.click();
    }

}
