package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver dr= new ChromeDriver();
		
		dr.get("https://practicetestautomation.com/practice-test-login/");
	
		dr.manage().window().fullscreen();
		dr.findElement(By.name("username")).sendKeys("student");
		dr.findElement(By.name("password")).sendKeys("Password123");
		
		dr.findElement(By.id("submit")).click();
		
	

	}

}
