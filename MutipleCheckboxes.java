package com.automation.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MutipleCheckboxes {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement sunday=driver.findElement(By.xpath("//input[@type=\"checkbox\"][1]"));
		sunday.click();
		WebElement monday=driver.findElement(By.id("monday"));
		monday.click();
		WebElement tuesday=driver.findElement(By.xpath("//input[@id=\"tuesday\"]"));
		tuesday.click();
		WebElement wednesday=driver.findElement(By.xpath("(//input[@class='form-check-input' and @type='checkbox'])[4]"));
		wednesday.click();
		WebElement thursday=driver.findElement(By.xpath("//input[@value=\"thursday\"]"));
		thursday.click();
		System.out.println("sunday: "+sunday.isSelected());
		System.out.println("monday: "+monday.isSelected());
		System.out.println("tuesday: "+tuesday.isSelected());
		System.out.println("wednesday: "+wednesday.isSelected());
		System.out.println("thursday: "+thursday.isSelected());
		if(sunday.isSelected())
		{
			sunday.click();
		}
		if(tuesday.isSelected())
		{
			tuesday.click();
		}
		System.out.println("After Deselecting");
		System.out.println("sunday: "+sunday.isSelected());
		System.out.println("tuesday: "+tuesday.isSelected());
		driver.quit();
	}

}
