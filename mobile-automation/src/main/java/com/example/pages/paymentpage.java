package com.example.pages;

import java.util.List;

import org.openqa.selenium.By;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

public class paymentpage {

	
	private AndroidDriver<AndroidElement> driver;

public paymentpage(AndroidDriver<AndroidElement> driver) {
	this.driver=driver;
}

//locators
        
private By UPIid = By.xpath("//*[contains(@text,'UPI ID*')]");
private By Amount = By.xpath("//*[contains(@text,'Amount*')]");
private By Merchantname = By.xpath("//*[contains(@text,'Merchant Name')]");
private By Category=By.xpath("//android.view.ViewGroup[@content-desc=\"Expense category, Uncategorized\"]");
private By Purpose= By.xpath("//*[contains(@text,'Purpose')]");
private By Pay=By.xpath("//android.view.ViewGroup[@content-desc=\"Pay\"]");
private By pin=By.xpath("//android.widget.EditText[@content-desc=\"4-Digit PIN Input\"]");
private By BackToHome=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.view.ViewGroup");
private By backArrow=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.ImageView");
private By Food=By.xpath("//android.view.ViewGroup[@content-desc=\"Food\"]");
private By Materials=By.xpath("//android.view.ViewGroup[@content-desc=\"Materials/Supplies\"]");
private By uploadqr=By.xpath("//android.view.ViewGroup[@content-desc='Upload from gallery']");
private By qrimage=By.xpath("//android.widget.FrameLayout[@content-desc=\"Photo taken on Oct 24, 2025, 3:35:15 PM\"]/androidx.cardview.widget.CardView/android.widget.FrameLayout/android.widget.ImageView");

private By Transactions= By.xpath("//android.widget.TextView[@text='Transaction History']/following-sibling::android.view.ViewGroup");

private By status= By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.TextView");
private By utr= By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.TextView[3]");
private By Tranid_tran_detail= By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.TextView[5]");
private By Purpose_tran_detail= By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.TextView[7]");
private By merchantname_tran_detail=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.TextView[9]");
private By upiid_tran_detail=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.TextView[11]");
private By expcat_tran_detail=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.view.ViewGroup[3]");

private By approvalstatus_tran_detail=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.TextView");



//actions
public void qrimage() {
	driver.findElement(qrimage).click();
}

public void backarrow() {
	driver.findElement(backArrow).click();
}

public String paymentstatus() {
	return driver.findElement(status).getText();
}

public String paymentutr() {
	return driver.findElement(utr).getText();
}

public String Transactionid() {
	return driver.findElement(Tranid_tran_detail).getText();
}

public String purpose() {
	return driver.findElement(Purpose_tran_detail).getText();
}

public String Merchantname() {
	return driver.findElement(merchantname_tran_detail).getText();
}

public String PAidto() {
	return driver.findElement(upiid_tran_detail).getText();
}

public String Approvalstatus() {
	return driver.findElement(approvalstatus_tran_detail).getText();
}

public void BacktoHomeScreen() {
	driver.findElement(BackToHome).click();
}

public void Food() {
	driver.findElement(Food).click();
}

public void Uploadqr() {
	driver.findElement(uploadqr).click();
}

public  void categorydropdown() {
driver.findElement(Category).click();
}

public void Enterupiid(String upid) {
	driver.findElement(UPIid).sendKeys(upid);
}
public void Enteramount(String num) {
	driver.findElement(Amount).sendKeys(num);
}

public void Merchantname(String name) {
	driver.findElement(Merchantname).sendKeys(name);
}

public void Purposefield(String txt) {
	driver.findElement(Purpose).sendKeys(txt);
}
public void PayButton() {
	driver.findElement(Pay).click();
}

public void Pin() {
	driver.findElement(pin).click();
}


public void EnterPin(String num) {
	driver.findElement(pin).sendKeys(num);
}
}



