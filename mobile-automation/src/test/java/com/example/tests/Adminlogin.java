package com.example.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.example.base.AdminBaseTest;
import com.example.pages.adminlogin;

import Utils.OtpFetcher;


public class Adminlogin extends AdminBaseTest{
 @Test
    public void test() throws Exception {
		adminlogin a= new adminlogin(driver);
		a.enternumber("9047576699");
		a.otpButton();
		Thread.sleep(16000);
		String otp=OtpFetcher.getOtpFromGmail("nethaji@escrowstack.io", "pkiv lluf dkea hjlh");
	
		 if (otp == null) {
	            throw new Exception("OTP not found in email");
	        }

	        System.out.println("Fetched OTP: " + otp); 
	        
           a.otpfield(otp); 
           a.verifyotp();
           a.axisbrand();
           a.proceedbutton();
 
 }
	
	
}
