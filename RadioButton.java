package com.automation.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RadioButton {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/radio-button");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement yesLabel=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for=\"yesRadio\"]")));
		yesLabel.click(); 
		WebElement yesRadio=driver.findElement(By.id("yesRadio"));
		System.out.println("Verification of yes");
		System.out.println("Displayed: "+yesLabel.isDisplayed());
		System.out.println("Enabled: "+yesRadio.isEnabled());
		System.out.println("Selected: "+yesRadio.isSelected());
		WebElement impressiveLabel=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for=\"impressiveRadio\"]")));
		impressiveLabel.click();
		WebElement impressiveRadio=driver.findElement(By.id("impressiveRadio"));
		System.out.println("Verification of impressive");
		System.out.println("Dispalyed: "+impressiveLabel.isDisplayed());
		System.out.println("Enabled: "+impressiveRadio.isEnabled());
		System.out.println("Selected: "+impressiveRadio.isSelected());
		driver.quit();

	}

}
