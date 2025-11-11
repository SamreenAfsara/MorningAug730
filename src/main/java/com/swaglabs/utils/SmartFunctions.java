package com.swaglabs.utils;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SmartFunctions {

	private WebDriver driver;
	private ReadLocator read;
	public SmartFunctions(String pagename,WebDriver driver)
	{
		 read = new ReadLocator(pagename);
		 this.driver=driver;
	}
	
	
	private By getLocator(String elementname)
	{
		String locatorvalue = read.getLocatorValue(elementname);
		String values[]=locatorvalue.split(":");
		By locator = null;
		switch(values[0])
		{
		case "id":  locator=By.id(values[1]); break;
		
		case "css": locator=By.cssSelector(values[1]); break;
		case "xpath": locator=By.xpath(values[1]); break;
		case "name": locator=By.name(values[1]); break;
		}
		
		return locator;
	}
	protected WebElement getElement(String elementname)
	{
		By locator=getLocator(elementname);
		
		return driver.findElement(locator);
	}
	
	protected List<WebElement> getElements(String elementname)
	{
                By locator=getLocator(elementname);
		return driver.findElements(locator);
	}
	
	protected void enterText(String elementname,String data)
	{
		getElement(elementname).sendKeys(data);
	}
	
	protected void click(String elementname)
	{
		getElement(elementname).click();
	}
	
	protected String getText(String elementname)
	{
		return getElement(elementname).getText();
	}
	
	protected boolean isVisible(String elementname)
	{
		try
		{
			return getElement(elementname).isDisplayed();
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
}
