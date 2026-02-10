package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BenefitsPage extends BtlBasePage{
    private WebDriverWait wait;
    public BenefitsPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By breadcrumbsLocator = By.cssSelector(".breadcrumbs, #ctl00_PlaceHolderTitleBreadcrumb_siteMapPath");
    private By benefitsMenuLink = By.linkText("קצבאות והטבות");
    public void navigateToBenefitsMainPage() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(benefitsMenuLink));
        click(link);
    }
    public void clickCategory(String categoryName) {
        List<WebElement> elements = driver.findElements(By.partialLinkText(categoryName));

        boolean clicked = false;
        for (WebElement el : elements) {
            if (el.isDisplayed()) {
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(el));
                    el.click();
                    clicked = true;
                    break;
                } catch (Exception e) {
                    continue;
                }
            }
        }
        if (!clicked) {
            throw new RuntimeException("לא נמצא קישור גלוי (Visible) עבור הקטגוריה: " + categoryName);
        }
    }
    public String getBreadcrumbsText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumbsLocator)).getText();
    }
}
