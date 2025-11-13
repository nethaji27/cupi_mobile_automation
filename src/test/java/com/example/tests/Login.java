package com.example.tests;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;

import com.example.base.BaseTest;
import Utils.ConfigReader;
import Utils.OtpFetcher;
import com.example.pages.loginpage;

public class Login extends BaseTest {

    @Test(groups = {"logingroup"})	
    public void login() throws Exception {
        String ph = ConfigReader.get("phonenumber");
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        loginpage l = new loginpage(driver);

        try {
            // Try clicking unlock button if visible
            if (l.unlockbutton().isDisplayed()) {
                l.unlockbutton().click();
                System.out.println("Unlock button found — clicked successfully.");
                return; // stop further execution after unlock
            }
        } catch (NoSuchElementException e) {
            System.out.println("Unlock button not found — continuing with login flow.");
        }

        // Proceed with login if unlock button not found
        l.Phonenumber(ph);
        l.otpbutton();
        l.otpbutton();

        Thread.sleep(12000); // Wait for OTP to arrive

        String otp = OtpFetcher.getOtpFromGmail("nethaji@escrowstack.io", "pkiv lluf dkea hjlh");

        if (otp == null) {
            throw new Exception("OTP not found in email");
        }

        System.out.println("Fetched OTP: " + otp);

        l.otpfields(otp);
        l.verifyotp();
        l.Axisflow();
        l.proceedbutton();
    }
}
