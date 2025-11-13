package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.homepage;
import com.example.pages.paymentpage;
import Utils.ConfigReader;
import io.appium.java_client.android.AndroidElement;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class payment extends BaseTest {
	
	public static String apputr;
	public static String transactionid;
	public static String Approvalstatus;
	public static String paymentstatus;
	public static String merchantname;
	
	

    // Helper method to extract remaining limit (before "/")
    private BigDecimal extractRemainingLimit(String limit) {
        // Example: "₹2497.6/2500"
        String remaining = limit.split("/")[0];
        String clean = remaining.replaceAll("[^0-9.]", "");
        return new BigDecimal(clean);
    }

    @Test                  
    public void validupiidpayout() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        homepage h = new homepage(driver);
        paymentpage p = new paymentpage(driver);
        h.UnLockButton();

        // --- Pre Transaction ---
        String Dailylimit = h.Dailylimit();
        System.out.println("Daily limit before making transaction " + Dailylimit);

        String MonthlyLimit = h.Monthlylimit();
        System.out.println("Monthly limit before making transaction " + MonthlyLimit);

        // --- Transaction Flow ---
        h.Upiid();
        p.Enterupiid(ConfigReader.get("upiid"));
        p.Enteramount(ConfigReader.get("amount"));
        p.Merchantname("nethajitest");
        p.categorydropdown();
        p.Food();
        p.PayButton();
        p.EnterPin("1997");
        p.PayButton();
        p.BacktoHomeScreen();

        // --- Transaction History Check ---
        List<AndroidElement> transactions = driver.findElements(
                By.xpath("//android.widget.TextView[@text='Transaction History']/following-sibling::android.view.ViewGroup")
        );

        if (transactions.size() > 0) {
            AndroidElement latestTransaction = transactions.get(0);
            String details = latestTransaction.getAttribute("content-desc");
            System.out.println("Latest transaction: " + details);
            latestTransaction.click();

            // Wait for the UTR status element
            WebDriverWait wait = new WebDriverWait(driver, (60));
            By utrStatusLocator = By.xpath(
                    "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout" +
                            "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView" +
                            "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup/android.widget.TextView[3]"
            );

            WebElement utrStatus = null;
            try {
                utrStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(utrStatusLocator));
            } catch (TimeoutException e) {
                System.out.println("⚠️ UTR status element not visible within 60 seconds.");
            }

            // --- Wait for status change from "Processing" ---
         // --- Wait for status change from "Processing" (ensures full 60s wait) ---
         // --- Wait for UTR status to update from "Processing" ---
            if (utrStatus != null) {
                System.out.println("⌛ Waiting up to 120 seconds for UTR to change from 'Processing'...");

                long start = System.currentTimeMillis();
                long timeout = 120 * 1000; // 120 seconds
                boolean updated = false;

                while (System.currentTimeMillis() - start < timeout) {
                    try {
                        WebElement element = driver.findElement(utrStatusLocator);
                        String Apputr = element.getText().trim();
                        System.out.println("Current UTR status: " + Apputr);

                        if (!Apputr.equalsIgnoreCase("Processing") && !Apputr.equalsIgnoreCase("Processing...")) {
                            System.out.println("✅ UTR status updated: " + Apputr);
                            updated = true;
                            break;
                        }
                    } catch (StaleElementReferenceException e) {
                        System.out.println("⚠️ UTR element went stale, re-fetching...");
                    } catch (Exception e) {
                        System.out.println("⚠️ Error while checking UTR: " + e.getMessage());
                    }

                    Thread.sleep(5000);
                    System.out.println("...waiting...");
                }

                if (!updated) {
                    System.out.println("⚠️ Still showing 'Processing' after waiting full 120 seconds.");
                }

                long waited = (System.currentTimeMillis() - start) / 1000;
                System.out.println("⏱️ Total wait time: " + waited + " seconds");
            }


           

        } else {
            System.out.println("❌ No transactions found in history.");
        }

        // --- Print Post Transaction Data ---
        System.out.println("Approval Status: " + p.Approvalstatus());
        System.out.println("Payment UTR: " + p.paymentutr());
        
      //storing for reuse   
     apputr=p.paymentutr();
      transactionid=p.Transactionid();
        Approvalstatus=p.Approvalstatus();
        paymentstatus=p.paymentstatus();
        merchantname=p.Merchantname();
        String purpose=p.purpose();
        
        p.backarrow();
        
        // --- Post Transaction Limits ---
        String postDailylimit = h.Dailylimit();
        System.out.println("Daily limit after making transaction " + postDailylimit);

        String postMonthlyLimit = h.Monthlylimit();
        System.out.println("Monthly limit after making transaction " + postMonthlyLimit);

        // --- Validation ---
        BigDecimal Transactionamount = new BigDecimal(ConfigReader.get("amount"));
        BigDecimal Predailylimit = extractRemainingLimit(Dailylimit);
        BigDecimal Premonthlylimit = extractRemainingLimit(MonthlyLimit);
        BigDecimal Postdailylimit = extractRemainingLimit(postDailylimit);
        BigDecimal Postmonthlimit = extractRemainingLimit(postMonthlyLimit);
         
  System.out.println(Postdailylimit.setScale(2,RoundingMode.HALF_UP));
        Postmonthlimit.setScale(2,RoundingMode.HALF_UP);
        
        
        BigDecimal ExpectedDailylimit = Predailylimit.subtract(Transactionamount);
        BigDecimal ExpectedMonthlylimit = Premonthlylimit.subtract(Transactionamount);

        SoftAssert s = new SoftAssert();
        s.assertEquals(Postdailylimit, ExpectedDailylimit, "Daily limit mismatch!");
        s.assertEquals(Postmonthlimit, ExpectedMonthlylimit, "Monthly limit mismatch!");
        s.assertAll();

        System.out.println("✅ All validations passed successfully.");
   
    
    
    
    
    }
    
    
    
}
	

	//@Test
//	public void uploadqr() {
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		   
//		homepage h = new homepage(driver);
//		paymentpage p = new paymentpage(driver);
//		h.UnLockButton();
//		
//		//pre transaction
//				String Dailylimit = h.Dailylimit();
//				System.out.println("Daily limit before making transaction" + Dailylimit);
//				
//			
//				String MonthlyLimit = h.Monthlylimit();
//				System.out.println("Monthly limit before making transaction" + MonthlyLimit);
//		//transaction
//		        h.Upiid();
//		        p.Uploadqr();
//		        p.qrimage();
//		        p.Enteramount(ConfigReader.get("amount"));
//		        p.PayButton();
//		        p.EnterPin("1999");
//		        p.PayButton();
//		
//	}
//	
//	
	
	
