package com.saucedemo.page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SaucedemoHomepage {
	WebDriver driver;
	WebDriverWait wait;
	By product = By.xpath("//*[@id=\"header_container\"]/div[2]/span");
	By cartbutton = By.cssSelector(".btn.btn_primary.btn_small.btn_inventory");
	public SaucedemoHomepage(WebDriver driver,WebDriverWait wait) {
		this.driver = driver;
		this.wait =wait;
	}
	
	public String textVerify() {
		
        WebElement element = wait.until( ExpectedConditions.visibilityOfElementLocated(product));
		return element.getText();
	}
	public String addtoCartbuttontextVerify() {
		
		String text = driver.findElement(cartbutton).getText();
	    return text;
		
	}
	public void addAllProductsToCart() {

	    List<WebElement> products = driver.findElements(cartbutton);

	    for (WebElement product : products) {
	        product.click();
	    }

	}
	
}
