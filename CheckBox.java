package com.automation.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/checkbox");
		WebElement home=driver.findElement(By.xpath("//span[@class=\"rc-tree-checkbox\"]"));
		home.click();
		System.out.println("Displayed: "+home.isDisplayed());
		System.out.println("Enabled: "+home.isEnabled());
		System.out.println("Selected: "+home.isSelected());
		driver.quit();
				

	}

}
