package com.example.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Utils.ConfigReader;

public class Integrationtest {
@Test
	public void test() {
		
		String user_side_utr = payment.apputr;
		String user_side_merchantname = payment.merchantname;
		String user_side_transactionid = payment.transactionid;
		String admin_side_utr = Adminpayment.admin_utr;
		String admin_amount = Adminpayment.admin_amount;
		String admin_paidto = Adminpayment.admin_merchantname;
       String user_side_amount=ConfigReader.get("amount");
        System.out.println(user_side_merchantname);
		System.out.println(user_side_utr);
		System.out.println(admin_side_utr);
		System.out.println(admin_paidto);
		System.out.println(user_side_amount);
		
		
		
		SoftAssert s= new SoftAssert();
		
		// ✅ Assertions for cross-verification
		Assert.assertEquals(user_side_utr, admin_side_utr,"utr mismatch");
		Assert.assertEquals(user_side_merchantname, admin_paidto,"merchant name mismatch");
		Assert.assertEquals(user_side_amount, admin_amount,"amount mismatch");
		//Assert.assertEquals(user_side_utr, admin_side_utr,"utr mismatch");
       s.assertAll();
           
}
}
