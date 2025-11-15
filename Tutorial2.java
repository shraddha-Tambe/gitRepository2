package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tutorial2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver dr= new ChromeDriver();
		
		dr.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		Thread.sleep(2000);
		dr.findElement(By.xpath("//input[@id='name]//following :: input[2]"));
		
	}

}
