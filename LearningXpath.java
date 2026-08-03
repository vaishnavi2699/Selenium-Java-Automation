package com.automation.tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningXpath {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		WebElement userName=driver.findElement(By.xpath("//input[@id=\"userName\"]"));
		userName.sendKeys("Vaishnavi");
		WebElement  email=driver.findElement(By.xpath("//input[@id=\"userEmail\"]"));
		email.sendKeys("padalavyshnavivyshu@gmail.com");
		WebElement currentAddress=driver.findElement(By.xpath("//textarea[@id=\"currentAddress\"]"));
		currentAddress.sendKeys("Hyderabad");
		WebElement submit=driver.findElement(By.xpath("//button[@id=\"submit\"]"));
		submit.click();
		driver.close();
		  
		

	}

}
