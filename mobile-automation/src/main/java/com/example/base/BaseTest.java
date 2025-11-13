package com.example.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {

    protected AndroidDriver<AndroidElement> driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();

        // Device/emulator name
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "Pixel_6a");

        // App package & activity
        caps.setCapability("appPackage", "app.cupi.upi.corporate.expense");
        caps.setCapability("appActivity", "app.cupi.upi.corporate.expense.MainActivity");

        // No reset, optional
        caps.setCapability("noReset", true);

        // Appium server URL
        URL serverURL = new URL("http://127.0.0.1:4723/wd/hub");

        driver = new AndroidDriver<>(serverURL, caps);
    }

//    @AfterClass
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
  //  }

   

    public AndroidDriver<AndroidElement> getDriver() {
        return driver;
    }
}
