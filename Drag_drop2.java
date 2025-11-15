package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_drop2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr=new ChromeDriver();
		dr.get("https://demo.guru99.com/test/drag_drop.html");
		
		 WebElement wb=dr.findElement(By.id("fourth"));
		 WebElement wb1=dr.findElement(By.id("amt7"));
		 
		 Actions a1=new Actions(dr);
		 a1.dragAndDrop(wb, wb1).build().perform();
		 Thread.sleep(2000);
		 
		 WebElement wb2=dr.findElement(By.id("credit2"));
		 WebElement wb3=dr.findElement(By.id("bank"));
		 
		 Actions a2=new Actions(dr);
		 a2.dragAndDrop(wb2, wb3).build().perform();
		 Thread.sleep(2000);
	}

}
