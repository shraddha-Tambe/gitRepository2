package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Web_page {

	public static void main(String[] args) throws InterruptedException {
       WebDriver dr= new ChromeDriver();
		
		dr.get("https://practicetestautomation.com/practice-test-login/");
	
		dr.manage().window().fullscreen();
		WebElement we= dr.findElement(By.id("username"));
		we.click();
		we.sendKeys("Shraddha");
		Thread.sleep(2000);
        WebElement we1= dr.findElement(By.id("submit"));
		we1.click(); 
		Thread.sleep(2000);
	
		Thread.sleep(2000);
		WebElement message =dr.findElement(By.id("error"));
		System.out.println(message.getText());
		WebElement we3= dr.findElement(By.id("username"));
		we3.click();
		we3.sendKeys("student");
		WebElement we2= dr.findElement(By.id("password"));
		we2.click();
		we2.sendKeys("Passwor3");
		WebElement we4= dr.findElement(By.id("submit"));
		we4.click();
		WebElement message1 =dr.findElement(By.id("error"));
		System.out.println(message1.getText());

		
/*		
		String s=we.getAttribute("value");
		System.out.println(s);
		
		System.out.println(we.isDisplayed());
		
		System.out.println(we.isEnabled());
		
		System.out.println(we.isSelected());
		
		System.out.println(we.getLocation());
		
		System.out.println(we.getSize());
	
		System.out.println(we.getTagName());
		
		System.out.println(we.getText());
		
		*/
		
		
		
	
		

	}

}
