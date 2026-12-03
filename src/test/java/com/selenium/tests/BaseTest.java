package com.selenium.tests;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.selenium.utils.Constants;

public class BaseTest {
	
	ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();;
	static ExtentReports report;
	String browser;
	
	@BeforeSuite
	public void extentReportsIntilisation()
	{
		ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter("test-output//ExtentReport.html");
		report = new ExtentReports();
		report.attachReporter(extentSparkReporter);
	}
	
	@Parameters("browser")
	@BeforeTest
	public void driverIntialization(String browser)
	{
		
		if(browser.equalsIgnoreCase("Chrome"))
		{
			System.setProperty("webdriver.chrome.driver",Constants.chromeDriverPath);
			driver.set(new ChromeDriver());
			this.browser=browser;
		}
		else if(browser.equalsIgnoreCase("Edge"))
		{
			System.setProperty("webdriver.edge.driver",Constants.edgeDriverPath);
			driver.set(new EdgeDriver());
			this.browser=browser;
		}
		else
		{
			System.setProperty("webdriver.firefox.driver",Constants.edgeDriverPath);
			driver.set(new FirefoxDriver());
			this.browser=browser;
		}
		
	}
	
	
	@BeforeMethod
	public void setup(Method methodName)
	{
		ExtentTest locaExtentTest = report.createTest(methodName.getName()+"-"+ browser);
		test.set(locaExtentTest);
		driver.get().get(Constants.baseURL);
		driver.get().manage().window().maximize();
		
	}
	
	@AfterMethod
	public void testClosure()
	{
		if(driver.get()!=null)
		{
			driver.get().quit();
		}
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.remove();
		test.remove();
	}
	
	@AfterSuite
	public void extentReportFlush()
	{
		report.flush();
	}

}
