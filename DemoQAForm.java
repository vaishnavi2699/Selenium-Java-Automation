package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQAForm {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement username=driver.findElement(By.id("userName"));
		username.sendKeys("Vaishnavi");
		Thread.sleep(2000);
		driver.findElement(By.id("userEmail")).sendKeys("padalavyshnavivyshu@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("currentAddress")).sendKeys("Malampet");
		Thread.sleep(2000);
		driver.findElement(By.id("permanentAddress")).sendKeys("Malampet");
		Thread.sleep(2000);
		driver.findElement(By.id("submit")).click();
		driver.close();

	}

}
