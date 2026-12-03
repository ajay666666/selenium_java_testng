package com.selenium.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

public class Utils {
	
	WebDriver driver;
	
	
	public Utils(WebDriver driver) {
		this.driver=driver;
	}
	
	public void clickOnWebElement(WebElement element)
	{
		element.click();
	}
	
	public void enterText(WebElement element, String data)
	{
		element.sendKeys(data);
	}
	
	
	
	public void attachScreenShotToExtentReport(ExtentTest test, String stepDescription) throws IOException
	{
		
		try
		{
			TakesScreenshot screenshot = (TakesScreenshot) driver;
			File src= screenshot.getScreenshotAs(OutputType.FILE);
			
			String screenshotName = Thread.currentThread().getId()+"_"+System.currentTimeMillis() + ".png";
			String destinationPath = "test-output/screenshots/"+screenshotName;
			File target = new File(destinationPath);
			FileUtils.copyFile(src, target);
			test.pass(stepDescription,MediaEntityBuilder.createScreenCaptureFromPath("screenshots/"+screenshotName).build());
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
