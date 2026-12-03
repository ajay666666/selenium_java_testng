package com.selenium.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.selenium.utils.Utils;

public class SwagLabLoginPageObject {
	
	
	@FindBy(id="user-name")
	WebElement username;
	
	
	@FindBy(id="password")
	WebElement password;
	
	
	@FindBy(id="login-button")
	WebElement loginBtn;
	
	Utils utils;
	
	public SwagLabLoginPageObject(WebDriver driver) {
		
		PageFactory.initElements(driver,this);
		utils = new Utils(driver);
	}
	
	
	
	public void enterUsername(String username)
	{
		this.utils.enterText(this.username, username);
	}
	
	public void enterPassword(String password)
	{
		this.utils.enterText(this.password, password);
	}
	
	
	public void clickOnLoginButton()
	{
		this.utils.clickOnWebElement(this.loginBtn);
	}

}
