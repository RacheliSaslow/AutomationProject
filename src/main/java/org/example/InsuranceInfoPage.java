package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InsuranceInfoPage extends BtlBasePage{
    public InsuranceInfoPage(WebDriver driver){
        super(driver);
    }

    public CalculatorPage enterCalculator(){
        WebElement calcLink = driver.findElement(By.partialLinkText("מחשבון לחישוב דמי הביטוח"));
        click(calcLink);
        return new CalculatorPage(driver);
    }
}
