package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_drop {

	public static void main(String[] args) {
		WebDriver dr=new ChromeDriver();
		dr.get("https://demo.automationtesting.in/Static.html");
		dr.manage().window().fullscreen();
		
	    WebElement wb=dr.findElement(By.id("angular"));
	    WebElement wb2=dr.findElement(By.id("mongo"));
	    WebElement wb3=dr.findElement(By.id("node"));
	    WebElement wb1=dr.findElement(By.id("droparea"));
	    
	    Actions a=new Actions(dr);
	    a.dragAndDrop(wb, wb1).build().perform();
	    
	    Actions a1=new Actions(dr);
	    a1.dragAndDrop(wb2, wb1).build().perform();
	    
	    Actions a2=new Actions(dr);
	    a2.dragAndDrop(wb3, wb1).build().perform();

	}

}
