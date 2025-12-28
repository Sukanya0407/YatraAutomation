package com.yatra.automation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicElement {

	public static void main(String[] args) {
		WebDriver wd=new ChromeDriver();
		wd.get("https://practice.expandtesting.com/dynamic-table");
		
		wd.manage().window().maximize();
		
		
		
	WebElement table=	wd.findElement(By.xpath("//table[contains(@class,\"table table-striped\")]"));
	Map<String, Integer> headermap= new HashMap<String, Integer>(); // to store header names and their index positions
	
	List<WebElement> headerlist=	table.findElements(By.xpath(".//thead/tr/th")); // to get all headers
	
	
	for(int index=0;index<headerlist.size();index++)
	{
		headermap.put(headerlist.get(index).getText(), index); // put header name and index in map
		
		
	}
	System.out.println("headermap " +headermap);
	
	List<WebElement> rowList= table.findElements(By.xpath(".//tbody/tr")); // to get all rows
	
	for(WebElement row:rowList)
	{
		List<WebElement> dataList=row.findElements(By.xpath(".//td")); // to get all data of a row
		System.out.println(dataList.get(0).getText()); // to get first column data
		System.out.println(dataList.get(1).getText()); 
		System.out.println(dataList.get(2).getText()); 
		System.out.println(dataList.get(3).getText()); 
		System.out.println(dataList.get(4).getText()); 
		System.out.println(dataList.get(5).getText()); 
	}
	
	}

}

