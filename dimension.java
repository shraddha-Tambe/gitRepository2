package com.test;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dimension {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr= new ChromeDriver();
		dr.get("https://www.google.com/");
		Dimension d = new Dimension(500, 850);
		dr.manage().window().setSize(d);
		Thread.sleep(2000);
		dr.get("https://www.gmail.com/");
		
	
	
	dr.close();
	}

}
