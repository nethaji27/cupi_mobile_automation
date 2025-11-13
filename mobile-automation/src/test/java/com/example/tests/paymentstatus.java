package com.example.tests;

import com.example.base.BaseTest;
import com.example.pages.homepage;
import com.example.pages.paymentpage;
import Utils.ConfigReader;
import io.appium.java_client.android.AndroidElement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class paymentstatus extends BaseTest {

    @Test
    public void validatePaymentStatus() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        homepage h = new homepage(driver);
        paymentpage p = new paymentpage(driver);

        h.UnLockButton();

        // --- Start Payment ---
        h.Upiid();
        String upiId = ConfigReader.get("upiid");
        String amount = ConfigReader.get("amount");
        p.Enterupiid(upiId);
        p.Enteramount(amount);
        p.Merchantname("hfwehfjefiejn");
        p.PayButton();
        p.EnterPin("1997");
        Thread.sleep(2000); // allow pin to process
        p.PayButton();
        Thread.sleep(4000); // wait for confirmation
        p.BacktoHomeScreen();

        // --- Today's date ---
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("d MMM yyyy"));
        System.out.println("Today's date: " + today);

        // --- Base XPath for today's transactions ---
        String txnBase = "//android.view.ViewGroup[contains(@content-desc, '" + today + "')]";

        String txnStatus = "PROCESSING";
        int maxWaitTime = 90; // seconds
        int pollInterval = 5; // seconds

        for (int elapsed = 0; elapsed <= maxWaitTime; elapsed += pollInterval) {
            System.out.println("Checking transaction status... (" + elapsed + "s elapsed)");

            // Find all today's transactions
            List<AndroidElement> txnList = getAllTransactions(txnBase);

            if (!txnList.isEmpty()) {
                // Pick the latest (bottom-most) transaction
                WebElement latestTxn = txnList.get(txnList.size() - 1);
                String desc = latestTxn.getAttribute("content-desc");

                // --- Print latest transaction details ---
                System.out.println("--------------------------------------------------");
                System.out.println("🧾 Latest Transaction Details:");
                System.out.println(desc);
                System.out.println("--------------------------------------------------");

                // Validate it’s the same transaction by matching amount & name
                if (desc.contains("nethaji") && desc.contains("₹" + amount)) {
                    if (desc.contains("YET TO SUBMIT BILL")) {
                        txnStatus = "SUCCESS";
                        System.out.println("✅ Transaction processed successfully.");
                        break;
                    } else if (desc.toLowerCase().contains("failed") || desc.toLowerCase().contains("declined")) {
                        txnStatus = "FAILED";
                        System.out.println("❌ Transaction failed detected.");
                        break;
                    } else {
                        txnStatus = "PROCESSING";
                    }
                } else {
                    System.out.println("Latest transaction does not match this test payment yet...");
                }
            } else {
                System.out.println("No transactions found for today yet...");
            }

            Thread.sleep(pollInterval * 1000);
        }

        System.out.println("Final Transaction Status: " + txnStatus);

        // --- Final Assertions ---
        switch (txnStatus) {
            case "SUCCESS":
                Assert.assertTrue(true, "✅ Payment processed successfully.");
                break;
            case "FAILED":
                Assert.fail("❌ Payment failed for UPI ID: " + upiId);
                break;
            case "PROCESSING":
                Assert.fail("⚠️ Payment still processing after waiting " + maxWaitTime + " seconds.");
                break;
            default:
                Assert.fail("❓ Unknown transaction state.");
        }
    }

    // --- Helper: Get all today's transactions ---
    private List<AndroidElement> getAllTransactions(String xpath) {
        try {
            driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
            return driver.findElements(By.xpath(xpath));
        } catch (Exception e) {
            return java.util.Collections.emptyList();
        } finally {
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        }
    }
}
