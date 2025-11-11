package com.swaglabs.testscripts;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.swaglabs.pages.Loginpage;
import com.swaglabs.pages.Productspage;
import com.swaglabs.utils.Browser;
import com.swaglabs.utils.DataConfigConstants;
import com.swaglabs.utils.ReadData;

public class LoginpageTest extends Browser{

	@BeforeMethod(alwaysRun=true)
	@Parameters("browsername")
	public void setup(String bname)
	{
		launchBrowser(bname);
		openURL();
	}
	
	@AfterMethod(alwaysRun=true)
	public void teardown()
	{
		closeBrowser();
	}
	
	@Test(groups="sanity")
	public void verifyLoginBtnFunctionalityWithBlankUsernameAndBlankPassword()
	{
		Loginpage loginpage = new Loginpage("loginpage",driver);
		loginpage.clickOnLoginBtn();
		Assert.assertEquals(loginpage.getErrorMsg(), DataConfigConstants.BLANK_USERNAME_ERRORMSG);
	}
	@Test(groups="sanity")
	public void verifyLoginBtnFunctionalityWithBlankPassword()
	{
		ReadData read = new ReadData("loginpage");
		String username=read.getData(8, 0);
		Loginpage loginpage = new Loginpage("loginpage",driver);
		loginpage.enterUsername(username);
		loginpage.clickOnLoginBtn();
		Assert.assertEquals(loginpage.getErrorMsg(), DataConfigConstants.BLANK_PASSWORD_ERRORMSG);
	}
	@Test(groups="sanity")
	public void verifyLoginBtnFunctionalityWithInvalidUsernameInValidPassword()
	{
		ReadData read = new ReadData("loginpage");
		List<String> logindata=read.getData(8);
		String uname=logindata.get(0);
		String pass =logindata.get(1);
		Loginpage loginpage = new Loginpage("loginpage",driver);
		loginpage.enterUsername(uname);
		loginpage.enterPassword(pass);
		loginpage.clickOnLoginBtn();
		Assert.assertEquals(loginpage.getErrorMsg(), DataConfigConstants.BLANK_INVALID_ERRORMSG);
	}
	
	@Test(groups="smoke")
	public void verifyLoginBtnFunctionalityWithValidUsernameInValidPassword() throws InterruptedException
	{
		ReadData read = new ReadData("loginpage");
		List<String> logindata=read.getData(1);
		String uname=logindata.get(0);
		String pass =logindata.get(1);
		Loginpage loginpage = new Loginpage("loginpage",driver);
		loginpage.enterUsername(uname);
		loginpage.enterPassword(pass);
		loginpage.clickOnLoginBtn();
		Thread.sleep(3000);
		Productspage productpage = new Productspage("productspage",driver);
		Assert.assertTrue(productpage.isProductTitleVisible());		
	}
	@Test(dataProvider="logindata",groups="smoke")
	public void verifyLoginBtnFunctionalityWithValidUsernameInValidPassword(String uname,String pass) throws InterruptedException
	{
		
		Loginpage loginpage = new Loginpage("loginpage",driver);
		loginpage.enterUsername(uname);
		loginpage.enterPassword(pass);
		loginpage.clickOnLoginBtn();
		Thread.sleep(3000);
		Productspage productpage = new Productspage("productspage",driver);
		Assert.assertTrue(productpage.isProductTitleVisible());		
	}
	
	
	
	@DataProvider(name="logindata")
	public Object[][] logindata()
	{
		ReadData read = new ReadData("loginpage");
		return read.getData();
		
	}
	
	
}
