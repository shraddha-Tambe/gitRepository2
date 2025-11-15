package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Tutorial {

	public static void main(String[] args) throws InterruptedException {
		

		WebDriver dr= new ChromeDriver();
		
		dr.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		
		dr.manage().window().maximize();
		
		WebElement wb=dr.findElement(By.id("name"));
		wb.click();
		wb.sendKeys("shraddha");
		
		WebElement wb1=dr.findElement(By.id("email"));
		wb1.click();
		wb1.sendKeys("shraddhat860@gmail.com");
		
//    	WebElement wb2=dr.findElement(By.id("gender"));
//		wb2.click();
		
	
		Thread.sleep(2000);
		WebElement wb3=dr.findElement(By.xpath("//input[@id='name']//following :: input[3]"));
		wb3.click();
		
		
		WebElement wb4=dr.findElement(By.id("mobile"));
		wb4.click();
		wb4.sendKeys("9172794613");
		
		WebElement wb5=dr.findElement(By.id("dob"));
		wb5.click();
		wb5.sendKeys("07-03-2001");
		
		WebElement wb6=dr.findElement(By.id("subjects"));
		wb6.click();
		wb6.sendKeys("Science");
		
		Thread.sleep(2000);
		WebElement wb7=dr.findElement(By.xpath("//input[@id='name']//following :: input[10]"));
		wb7.click();
		
		WebElement wb8=dr.findElement(By.xpath("//textarea[@id='picture']"));
		wb8.click();
		wb8.sendKeys("MET BKC Hostel");
	
		
		
		WebElement state=dr.findElement(By.xpath("//select[@id='state']"));
		Select sr=new Select(state);
		sr.selectByIndex(2);
		
		System.out.println(state.getText());
		
      WebElement city =dr.findElement(By.xpath("//select[@id='city']"));
      Select c=new Select(city);
      c.selectByIndex(2);
      System.out.println(city.getText());
      
      WebElement image=dr.findElement(By.name("picture"));
      image.sendKeys("C:\\Users\\CDAC\\Pictures\\Screenshots");
      
      Thread.sleep(2000);
      WebElement wb9=dr.findElement(By.xpath("//a[@href='login.php']"));
		wb9.click();
		
		
		
		
		
		
		
	}

}
