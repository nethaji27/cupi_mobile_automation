package com.example.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class adminhomepage {
    WebDriver driver;

    public adminhomepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(xpath = "//div[contains(@class,'Transaction_div__YfcOO')]")
    private WebElement availablebalance;

    @FindBy(xpath = "//input[contains(@placeholder,'Search')]")
    private WebElement usersearch;

    @FindBy(xpath = "//button[contains(text(),'Apply')]")
    private WebElement apply;

    @FindBy(xpath = "//div[contains(text(),'Year')]")
    private WebElement year;
    
    @FindBy(xpath = "//li[contains(text(),'2025')]")
    private WebElement currentyear;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]")
    private WebElement latesttransaction;
    
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[1]/div")
    private WebElement Date;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[2]/div")
    private WebElement purpose;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[3]/div")
    private WebElement PaidTo;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[4]/div")
    private WebElement AmountPaid;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[5]/div")
    private WebElement Upidid;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[6]/div")
    private WebElement Utr;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[7]/div")
    private WebElement TransactionStatus;
    
    @FindBy(xpath = "//tbody[contains(@class,'Transaction_tablebody__u9wzo')]/tr[1]/td[8]/div/span")
    private WebElement ApprovalStatus;
    
    
    
    
    
    // Actions
    public void usersearch() {
        usersearch.click();
        usersearch.clear();
        usersearch.sendKeys("Netaji");

        WebDriverWait wait = new WebDriverWait(driver, 15);

        // Wait for the dropdown option to be visible
        WebElement nethaji = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@role='listbox']//li[contains(., 'Netaji')]")
            )
        );

        // Scroll and click using JavaScript (reliable for hidden elements)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nethaji);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nethaji);
    }
    public void Currentyear() {
    	year.click();
    	currentyear.click();
    	
    }
    public void apply() {
        apply.click();
    }
    public String Date() {
    	return Date.getText();
    }
    public String purpose() {
    	return purpose.getText();
    }
    public String PaidTo() {
    	return PaidTo.getText();
    }
    public String AmountPaid() {
    	return AmountPaid.getText();
    }
    public String UPIID() {
    	return Upidid.getText();
    }
    
    public String UTR() {
    	return Utr.getText();
    }
    
    public String TxnStatus() {
    	return TransactionStatus.getText();
    }
    public String ApprovalStatus() {
    	return ApprovalStatus.getText();
    }

    
    
}
