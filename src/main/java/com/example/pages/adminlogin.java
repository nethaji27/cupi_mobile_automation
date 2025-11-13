package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class adminlogin {
 WebDriver driver;
 
 public adminlogin(WebDriver driver) {
	 this.driver =driver;
	 PageFactory.initElements(driver, this);
 }
 
 //locators
 @FindBy(id = ":r0:")
 private WebElement phonnumberinput;
 
 @FindBy(xpath = "//b[contains(text(),'Get OTP')]")
 private WebElement Getotp;
 
 @FindBy(xpath ="//div[contains(@class,'login_otpInputs__')]//input")
 private WebElement otpfield;
 
 @FindBy(xpath = "//b[contains(text(),'Verify OTP')]")
 private WebElement verifyotpbutton;
 
 
 @FindBy(xpath = "//div[contains(text(),'Escrow Stack Private Ltd')]")
 private WebElement axisbrand;
 
 private By pinelabsbrand = By.xpath("//div[contains(text(),'Wayne Enterprises Pvt Ltd')]");
 
 
 
 @FindBy(xpath = "//button[contains(text(),'Proceed')]")
 private WebElement proceedbutton; 

 //actions
 
 
 public void enternumber(String num) {
	phonnumberinput.click();
	 phonnumberinput.sendKeys(num);
 }
 
 public void otpButton() {
	 Getotp.click();
 }
 
 
 public void otpfield(String otp) {
	 otpfield.click();
	 otpfield.sendKeys(otp);
 }
 
 
 public void verifyotp() {
	 verifyotpbutton.click();
 }
 
 public void axisbrand() {
	 axisbrand.click();
	 
 }
 public void proceedbutton() {
	 proceedbutton.click();
 }
 
 
 }
