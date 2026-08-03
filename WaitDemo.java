package com.automation.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitDemo 
{

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");
		WebElement fullName=driver.findElement(By.xpath("//input[contains(@id,'userName')]"));
		fullName.sendKeys("Vaishnavi");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement submit=wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
		submit.click();
		driver.quit();
		

	}

}
