package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Task {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr=new ChromeDriver();
		WebDriver dr1=new FirefoxDriver();
		dr.get("https://www.google.com/");
		dr1.get("https://www.gmail.com/");
		
		dr.manage().window().maximize();
		dr1.manage().window().minimize();
		
		dr.get("https://www.google.com/");
		System.out.println(dr.getTitle());
		
		dr1.get("https://www.gmail.com/");
		System.out.println(dr1.getCurrentUrl());
		
		

		Thread.sleep(4000);
		dr.close();
		dr1.close();
	}

}
