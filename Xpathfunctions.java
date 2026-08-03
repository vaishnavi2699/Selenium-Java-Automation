package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathfunctions 
{

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");
		driver.findElement(By.xpath("//input[contains(@id,'userName')]")).sendKeys("vaishnavi");
		driver.findElement(By.xpath("//input[contains(@id,'userEmail')]")).sendKeys("vaishnavi@gmail.com");
		driver.findElement(By.xpath("//textarea[contains(@id,'currentAddress')]")).sendKeys("Hyderabad");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		driver.close();

	}

}
