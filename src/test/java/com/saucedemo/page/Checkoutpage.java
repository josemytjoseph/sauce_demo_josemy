package com.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkoutpage {
	WebDriver driver;
	WebDriverWait wait;
	
	public Checkoutpage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	By checkinfo = By.xpath("//*[@id=\"header_container\"]/div[2]/span");
	By cancel = By.xpath("//*[@id=\"cancel\"]");
	By continuebut = By.xpath("//*[@id=\"continue\"]");
	By firstname = By.xpath("//*[@id=\"first-name\"]");
	By lastname = By.xpath("//*[@id=\"last-name\"]");
	By zipcode = By.xpath("//*[@id=\"postal-code\"]");
	By finish = By.xpath("//*[@id=\"finish\"]");
	
	public String checkInfotextVerify() {
        
        WebElement element = wait.until( ExpectedConditions.visibilityOfElementLocated(checkinfo));
		return element.getText();
	}
	public String canceltextVerify() {
		
		String text = driver.findElement(cancel).getText();
	    return text;
		
	}
	public String continuetextVerify() {
		
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(continuebut));
		return element.getAttribute("value");
		
	}
	public void sendCheckoutValues(String first_name,String last_name,String zip_code) {
		
		driver.findElement(firstname).sendKeys(first_name);
		driver.findElement(lastname).sendKeys(last_name);
		driver.findElement(zipcode).sendKeys(zip_code);
	}
	public void continuebutClick() {
		driver.findElement(continuebut).click();
	}
	public void finishButtonClick() {
		driver.findElement(finish).click();
	}

}
