package com.swaglabs.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Browser {
// launch browser, open URL, close browser
	
	protected static WebDriver driver;
	
	protected static void launchBrowser(String browsername)
	{
		
		if(browsername.equalsIgnoreCase("chrome"))
			 driver=new ChromeDriver();
		else
		{
			System.setProperty("webdriver.edge.driver", "D:\\edgedriver_win64\\msedgedriver.exe");
			driver=new EdgeDriver();
			
		}
	}
	
	protected static void openURL(String url)
	{
		driver.get(url);
	}
	
	protected static void openURL()
	{
		driver.get("https://www.saucedemo.com/");
	}
	protected static void closeBrowser()
	{
		driver.close();
	}
	
	protected static void closeSession()
	{
		driver.quit();
	}
}
