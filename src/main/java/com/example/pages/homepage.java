package com.example.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class homepage {

	
	private AndroidDriver<AndroidElement> driver;
	
	
	public homepage(AndroidDriver<AndroidElement> driver) {
		this.driver=driver;
	}
	
	//Elements
	private By unlocknowButton=By.xpath("//android.view.ViewGroup[@content-desc=\"Unlock now\"]/android.widget.TextView");
	private By UpiIdButton=By.xpath("//android.view.ViewGroup[@content-desc=\"Pay to UPI ID\"]/android.widget.TextView");
	private By pertxnlimit=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[1]/android.widget.TextView[2]");
	private By Dailylimit=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.widget.TextView[2]");
	private By MonthlyLimit=By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[3]/android.widget.TextView[2]");
	
	//actions
	public void UnLockButton() {
		driver.findElement(unlocknowButton).click();
	}
	
	
	public void Upiid() {
    driver.findElement(UpiIdButton).click();
	}
	
	public String pertxnlimit() {
		 WebElement text=driver.findElement(pertxnlimit);
		String s=text.getText();
	return s;
	}
	
	public String Dailylimit() {
		WebElement text=driver.findElement(Dailylimit);
	String s=text.getText();
	return s;
	}
 
	public String Monthlylimit() {
		WebElement text=driver.findElement(MonthlyLimit);
	String s=text.getText();
	return s;
	} 

	}
