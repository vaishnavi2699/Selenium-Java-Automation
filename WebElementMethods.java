package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) 
	{
      WebDriver driver=new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://demoqa.com/text-box");
      WebElement fullName=driver.findElement(By.xpath("//input[contains(@id,'userName')]"));
      fullName.sendKeys("Vaishnavi");
      System.out.println("Displayed: "+fullName.isDisplayed());
      System.out.println("Enabled: "+fullName.isEnabled());
      System.out.println("Placeholder: "+fullName.getAttribute("placeholder"));
      fullName.clear();
      fullName.sendKeys("Ram");
      driver.findElement(By.xpath("//button[contains(@id,'submit')]")).click();
      driver.quit();
 
      

	}

}
