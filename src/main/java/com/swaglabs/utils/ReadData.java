package com.swaglabs.utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadData {

	private Sheet sheet;
	
	public ReadData(String filename)
	{
		String projectpath=System.getProperty("user.dir");
		String filepath=projectpath+"/src/main/resources/testdata/"+filename+".xlsx";
		File f = new File(filepath);
		if(!f.exists())
		{
			System.out.println("File not found : "+filepath);
			return;
		}
		
		try {
			
			FileInputStream instream  = new FileInputStream(f);
			Workbook wb = new XSSFWorkbook(instream);
			sheet=wb.getSheet("Sheet1");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}
	
	
	public String getData(int rowno,int cellno)
	{
		return sheet.getRow(rowno).getCell(cellno).getStringCellValue();
	}
	
	public List<String> getData(int rowno)
	{
		int cellscount=sheet.getRow(rowno).getLastCellNum(); // give count example 2 cells --> 2 it wont return index
	    List<String> rowdata = new ArrayList<String>();
	    for(int i=0;i<cellscount;i++)
	    {
	    	String data=sheet.getRow(rowno).getCell(i).getStringCellValue();
	    	rowdata.add(data);
	    }
	    return rowdata;
	}
	
	public String[][] getData()
	{
		int rowscount=sheet.getLastRowNum(); // it will return index example if 9 rows it will return 8
		int cellscount=sheet.getRow(0).getLastCellNum();// count
		
		String [][] tabledata= new String[rowscount][cellscount];
		int k=0,l;
		for(int i=1;i<=rowscount;i++)
		{
			l=0;
			for(int j=0;j<cellscount;j++)
			{
				String data=sheet.getRow(i).getCell(j).getStringCellValue();
				    tabledata[k][l]=data;
				       l++;
			}
			
			k++;
		}
		return tabledata;
		
	}
	
	
	public static void main(String[] args) {
		ReadData read = new ReadData("loginpage");
		String data=read.getData(8, 0);
		System.out.println(data);
		
		List<String> rowdata=read.getData(8);
		System.out.println(rowdata);
		
		
		String tabledata[][]=read.getData();
		for(int i=0;i<tabledata.length;i++)
		{
			for(int j=0;j<tabledata[i].length;j++)
			{
				System.out.print(tabledata[i][j]+"   ");
			}
			System.out.println();
		}
	}
}



/*
 
 
 Workbook
 sheets
 rows
 cell
 data
 */








