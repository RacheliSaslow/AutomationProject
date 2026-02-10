package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BtlBasePage extends BasePage {

    @FindBy(id = "TopQuestions")
    protected WebElement searchInput;

    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    protected WebElement searchButton;

    @FindBy(xpath = "//a[contains(text(), 'סניפים וערוצי שירות')]")
    protected WebElement branchesButton;

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    public void initElement() {
        WebElement menu = driver.findElement(By.id("menuId"));
        WebElement searchField = driver.findElement(By.id("searchFieldId"));
        WebElement searchButton = driver.findElement(By.id("searchButtonId")); // Replace with actual ID
        WebElement branchesButton = driver.findElement(By.id("branchesButtonId"));
    }

    public void clickMainMenu(BtlMenu menu) {
        String idToFind = menu.getElementId();
        WebElement menuItem = driver.findElement(By.id(idToFind));
        menuItem.click();
    }

    public void clickSubMenu(String subMenuId){
        WebElement subMenuItem = driver.findElement(By.id(subMenuId));
        subMenuItem.click();
    }

    public void performSearch(String textToSearch) {
        searchInput.clear();
        searchInput.sendKeys(textToSearch);
        searchButton.click();
    }

    public BranchesPage goToBranchesPage() {
        branchesButton.click();
        return new BranchesPage(driver); // מחזירה מופע של דף BranchesPage
    }
    public String getPageTitle(){
        WebElement title = driver.findElement(By.tagName("h1"));
        return getText(title);
    }
}
