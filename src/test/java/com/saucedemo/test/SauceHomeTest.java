package com.saucedemo.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.base.Baseclass;

public class SauceHomeTest extends Baseclass{
	
	@Test(priority=1)
	public void homeVerifyText() {
		String actText = home.textVerify();
		String expText = "Products";
		Assert.assertEquals(actText, expText,"Text mismatced");
	}
	
	@Test(priority=2)
	public void buttonTextVerify() {

	  String actual = home.addtoCartbuttontextVerify();
	    Assert.assertEquals(actual, "Add to cart");
	}
	@Test(priority=3)
	public void addAllProducts() {
		
	    home.addAllProductsToCart();
	    
	}
	

}
