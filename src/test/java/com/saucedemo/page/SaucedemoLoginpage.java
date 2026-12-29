package com.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SaucedemoLoginpage {
	WebDriver driver;
	By sdusername = By.xpath("//*[@id=\"user-name\"]");
	By sdpassword = By.xpath("//*[@id=\"password\"]");
	By loginbutton =By.xpath("//*[@id=\"login-button\"]");
	
	public SaucedemoLoginpage(WebDriver driver) {
		this.driver = driver;
	}
	public void SendValues(String username,String password) {
		driver.findElement(sdusername).sendKeys(username);
		driver.findElement(sdpassword).sendKeys(password);
	}
	public void loginClick() {
		driver.findElement(loginbutton).click();
	}
}
