package com.example.base;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AdminBaseTest {

	protected  WebDriver driver;
	
@Test
public void setup() {
     //automatically setup chromedriver
	WebDriverManager.chromedriver().setup();

//initialize chrome
	driver=new ChromeDriver();
	driver.get("https://admin.getcupi.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);


}
}