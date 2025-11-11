package com.swaglabs.pages;

import org.openqa.selenium.WebDriver;

import com.swaglabs.utils.SmartFunctions;

public class Productspage extends SmartFunctions{

	public Productspage(String pagename, WebDriver driver) {
		super(pagename, driver);
		
	}
	
	public boolean isProductTitleVisible()
	{
		return isVisible("productstitle");
	}

}
