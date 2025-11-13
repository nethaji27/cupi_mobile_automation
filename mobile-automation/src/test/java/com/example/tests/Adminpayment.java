package com.example.tests;

import org.testng.annotations.Test;

import com.example.pages.adminhomepage;
import com.example.pages.adminlogin;

public class Adminpayment extends Adminlogin {

	public static String admin_amount;
	public static String admin_utr;
	public static String admin_approvalstatus;
	public static String admin_merchantname;
	public static String admin_paymentstatus;
	
	
@Test	
public void dashboard() {
	adminhomepage a= new adminhomepage(driver);
	a.usersearch();
	a.Currentyear();
	a.apply();
	System.out.println(a.AmountPaid());
	System.out.println(a.UTR());
	System.out.println(a.ApprovalStatus());
    admin_amount=a.AmountPaid();
    admin_utr=a.UTR();
    admin_approvalstatus=a.ApprovalStatus();
    admin_merchantname=a.PaidTo();
    admin_paymentstatus=a.TxnStatus();


}
	
}
