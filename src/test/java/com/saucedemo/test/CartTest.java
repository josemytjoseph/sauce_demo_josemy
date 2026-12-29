package com.saucedemo.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.base.Baseclass;

public class CartTest extends Baseclass{
	
	@Test(priority=1)
	public void cartClick() {
		cart.cartClick();
	}
	
	@Test(priority=2)
	public void verifycartText() {
		String act = cart.carttextVerify();
		String expt = "Your Cart";
		Assert.assertEquals(act,expt);
	}
	
	@Test(priority=3)
	public void checkbuttonTextVerify() {

	  String actualcheck = cart.checkoutbuttontextVerify();
	   Assert.assertEquals(actualcheck, "Checkout");
	}
	@Test(priority=4)
	public void continueshopbuttonTextVerify() {

	  String actualcontine = cart.continueShoppingbuttontextVerify();
	   Assert.assertEquals(actualcontine, "Continue Shopping");
	}
	

	@Test(priority=5)
	public void checkoutClick() {
		cart.checkbuttonClick();
	}

}
