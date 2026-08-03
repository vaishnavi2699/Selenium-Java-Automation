package com.automation.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleCheckboxes {

	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.manage().window().maximize();
	    driver.get("https://testautomationpractice.blogspot.com/");
	    JavascriptExecutor js=(JavascriptExecutor)driver;
	    js.executeScript("window.scrollBy(0,500)");
	    List<WebElement> weekdays=driver.findElements(By.xpath("//div[@class=\"form-check form-check-inline\"]//input[@type='checkbox']"));
	    for(WebElement days:weekdays)
	    {
	      days.click();
	    	System.out.println(days.getAttribute("id")+":" +days.isSelected());
	    }
	    System.out.println("After deselcting");
	    for(WebElement days:weekdays)
	    {
	    	String dayName=days.getAttribute("id");
	    	if(dayName.equalsIgnoreCase("Sunday") || dayName.equalsIgnoreCase("Monday"))
	    	{
	    		
	    		if(days.isSelected())
	    		{
	    			days.click();
	    			//System.out.println(days.getAttribute("id")+":" +days.isSelected());
	    		}
	    	
	    	}
	    	System.out.println(days.getAttribute("id")+":"+days.isSelected());
	    }
	    driver.quit();

	}

}
