package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

public class loginpage {
private AndroidDriver<AndroidElement> driver;
	
	
	public loginpage(AndroidDriver<AndroidElement> driver) {
		this.driver=driver;
	}

//locators 
	
	private By Enterphoneno=By.xpath("//*[contains(@text,'Enter Phone no.')]");
	private By Getotpbutton=By.xpath("//android.widget.TextView[@text=\"Get OTP\"]");		
    private By otpfields=By.xpath("//android.widget.EditText[@content-desc=\"6-Digit OTP Input\"]");
    private By verfiyotp=By.xpath("//android.view.ViewGroup[@content-desc='Verify OTP']");
    private By Axisflow=By.xpath("//android.view.ViewGroup[@content-desc=\"Escrow Stack Private Ltd\"]");
    private By proceed=By.xpath("//android.view.ViewGroup[@content-desc=\"Proceed\"]");
    private By unlocknowButton=By.xpath("//android.view.ViewGroup[@content-desc=\"Unlock now\"]/android.widget.TextView");
    
//actions
    
	public void phoneinputfield() {
		driver.findElement(Enterphoneno).click();
	}
	
	public void otpbutton() {
		driver.findElement(Getotpbutton).click();
	}
	
	public void otpfields(String n) {
		driver.findElement(otpfields).sendKeys(n);
	}
	public void Phonenumber(String ph) {
		driver.findElement(Enterphoneno).sendKeys(ph);
	}
    public void verifyotp() {
    	driver.findElement(verfiyotp).click();
    }
	public void Axisflow() {
		driver.findElement(Axisflow).click();
	}
	public void proceedbutton() {
		driver.findElement(proceed).click();
	}
	public WebElement unlockbutton() {
		 WebElement unlockbutton=driver.findElement(unlocknowButton);
	return unlockbutton;
	}
}
