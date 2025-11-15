package com.test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_handling {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver dr=new ChromeDriver();
		
		dr.get("https://demo.automationtesting.in/Alerts.html");
		dr.manage().window().fullscreen();
		
		WebElement wb=dr.findElement(By.xpath("//button[@class='btn btn-danger']"));
		wb.click();
		Thread.sleep(2000);

		

	    Alert al=dr.switchTo().alert();
	    System.out.println(al.getText());
	    al.accept();
	    
	    WebElement wb1=dr.findElement(By.xpath("//a[@href='#CancelTab']"));
		wb1.click();
		WebElement wb2=dr.findElement(By.xpath("//button[@class='btn btn-primary']"));
		wb2.click();
		Thread.sleep(2000);

		Thread.sleep(2000);
		 Alert al1=dr.switchTo().alert();
		 System.out.println(al1.getText());
		 al1.accept();
		
		 WebElement wb3=dr.findElement(By.id("demo"));
		System.out.println(wb3.getText());
		 
	    
	  
	}

}
