package com.automation.tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo {

	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/dropdown");
		WebElement dropDown=driver.findElement(By.id("dropdown"));
		Select sel=new Select(dropDown);
		sel.selectByVisibleText("Option 1");
		sel.selectByValue("2");
		System.out.println("selected: "+sel.getFirstSelectedOption().getText());
		System.out.println(sel.isMultiple());
		List<WebElement> options=sel.getOptions();
		System.out.println("All Dropdown Options");
		for(WebElement option:options)
		{
			System.out.println(option.getText());
		}
		driver.quit();

	}

}
