package com.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Cartpage {
	
	WebDriver driver;
	WebDriverWait wait;

	public Cartpage(WebDriver driver,WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		
	}
	By cartclick = By.xpath("//*[@id=\"shopping_cart_container\"]/a");
	By yourcart = By.xpath("//*[@id=\"header_container\"]/div[2]/span");
	By checkbutton = By.xpath("//*[@id=\"checkout\"]");
	By conshopping =By.xpath("//*[@id=\"continue-shopping\"]");
	
	public void cartClick() {
		driver.findElement(cartclick).click();
	}
	public String carttextVerify() {
        
        WebElement element = wait.until( ExpectedConditions.visibilityOfElementLocated(yourcart));
		return element.getText();
	}
	public String checkoutbuttontextVerify() {
		
		String text = driver.findElement(checkbutton).getText();
	    return text;
		
	}
	public String continueShoppingbuttontextVerify() {
		
		String text = driver.findElement(conshopping).getText();
	    return text;
		
	}
	public void checkbuttonClick() {
		driver.findElement(checkbutton).click();
	}
	
	
}
