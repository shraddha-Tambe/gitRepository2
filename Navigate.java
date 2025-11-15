package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr= new ChromeDriver();
		dr.get("https://www.google.com/");
		Thread.sleep(2000);
		dr.get("https://www.gmail.com/");
		dr.navigate().back();
		
		System.out.println(dr.manage().window().getSize());
		dr.manage().window().maximize();
		System.out.println(dr.manage().window().getSize());
		dr.close();
	}

}
