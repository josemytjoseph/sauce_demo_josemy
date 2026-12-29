package com.saucedemo.base;
import java.awt.AWTException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.saucedemo.page.Cartpage;
import com.saucedemo.page.Checkoutpage;
import com.saucedemo.page.SaucedemoHomepage;
import com.saucedemo.page.SaucedemoLoginpage;

public class Baseclass {
	public static WebDriver driver;
	public WebDriverWait wait;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	
	public SaucedemoLoginpage login;
	public SaucedemoHomepage home;
	public Cartpage cart;
	public Checkoutpage checkout;
	@BeforeTest
	public void setup() {
		reporter = new ExtentSparkReporter("./Reports/myreport1.html");
		reporter.config().setDocumentTitle("Automationreport");
		reporter.config().setReportName("functional Test");
		reporter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows11");
		extent.setSystemInfo("Tester Name", "chrome");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	@BeforeMethod
	public void sdmethod(Method method) {
		test = extent.createTest(method.getName());
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		login = new SaucedemoLoginpage(driver);
		home =  new SaucedemoHomepage(driver,wait);
		cart = new Cartpage(driver,wait);
		checkout = new Checkoutpage(driver,wait);
		
	}
	
	@AfterMethod
	public void browserclose(ITestResult result){
		if (test == null) {
	        return;
	    }
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "test case failed is"+result.getName());
			test.log(Status.FAIL, "test case failed is"+result.getThrowable());
		}else if(result.getStatus()==ITestResult.SKIP){
			test.log(Status.SKIP, "test case skipped"+result.getName());
		}else if(result.getStatus()==ITestResult.SUCCESS) {
			test.log(Status.PASS, "test case passed is"+result.getName());
		}
	}
	@AfterTest
	public void teardown() {
		extent.flush();
	}
	
}
