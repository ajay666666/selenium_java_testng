package com.selenium.tests;

import java.io.IOException;

import org.testng.annotations.Test;
import com.selenium.pageobjects.SwagLabLoginPageObject;
import com.selenium.utils.Utils;

public class SwagLabLoginTest extends BaseTest
{
	
	SwagLabLoginPageObject loginPageObject;
	Utils utils;
	
	
	@Test
	public void swagLabLoginTest() throws IOException
	{
		loginPageObject = new SwagLabLoginPageObject(driver.get());
		utils = new Utils(driver.get());
		utils.attachScreenShotToExtentReport(test.get(),"Application Launched Successfully!!!!");
		loginPageObject.enterUsername("standard_user");
		utils.attachScreenShotToExtentReport(test.get(),"Entered Username");
		loginPageObject.enterPassword("secret_sauce");
		utils.attachScreenShotToExtentReport(test.get(),"Entered Password");
		loginPageObject.clickOnLoginButton();
		utils.attachScreenShotToExtentReport(test.get(),"LoggedIn Successfully");
	}

}
