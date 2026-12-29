package com.saucedemo.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.base.Baseclass;

public class CheckoutTest extends Baseclass{

	@Test(priority=1)
	public void verifyinfoText() {
		String act = checkout.checkInfotextVerify();
		String expt = "Checkout: Your Information";
		Assert.assertEquals(act,expt);
	}
	@Test(priority=2)
	public void cancelbuttonTextVerify() {

	  String actualcheck = checkout.canceltextVerify();
	   Assert.assertEquals(actualcheck, "Cancel");
	}
	
	@Test(priority=3)
	public void continuebuttonTextVerify() {

	  String actualcheck = checkout.continuetextVerify();
	   Assert.assertEquals(actualcheck, "Continue");
	}
	@Test(priority=4)
	public void checkoutValues() {
		checkout.sendCheckoutValues("josemy", "joseph", "6543768");
		checkout.continuebutClick();
	}
	@Test(priority=5)
	
	public void finishClick() {
		checkout.finishButtonClick();
	}
}
