package com.saucedemo.test;

import org.testng.annotations.Test;

import com.saucedemo.base.Baseclass;


public class SauceLoginTest extends Baseclass{
	
	@Test
	public void validLogin() {
		login.SendValues("standard_user", "secret_sauce");
		login.loginClick();
	}

}
