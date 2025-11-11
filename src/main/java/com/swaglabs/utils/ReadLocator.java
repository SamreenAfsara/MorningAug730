package com.swaglabs.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ReadLocator {

	private Properties pro;
	public ReadLocator(String filename)
	{
		String projectpath=System.getProperty("user.dir");
		String filepath=projectpath+"/src/main/resources/locators/"+filename+".properties";
		
		FileInputStream instream;
		try {
			instream = new FileInputStream(filepath);
		pro = new Properties();
		pro.load(instream);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public String getLocatorValue(String elementname)
	{
		return pro.getProperty(elementname);
	}
	
	public static void main(String[] args) {
		
		ReadLocator read = new ReadLocator("loginpage");
		String value=read.getLocatorValue("username");
		System.out.println(value);
	}
	
}
