package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;

import com.swaglabs.utils.SmartFunctions;

public class Loginpage extends SmartFunctions {

	public Loginpage(String pagename, WebDriver driver) {
		super(pagename, driver);
	}
	
	public void enterUsername(String uname)
	{
		enterText("username", uname);
	}
	
	public void enterPassword(String pass)
	{
		enterText("password", pass);
	}
	
	public String getErrorMsg()
	{
		return getText("errormsg");
	}
	
	public void clickOnLoginBtn()
	{
		click("loginbtn");
	}

}
