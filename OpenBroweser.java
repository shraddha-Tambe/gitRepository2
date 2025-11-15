package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
//import org.openqa.selenium.safari.SafariDriver;

public class OpenBroweser {

	public static void main(String[] args) throws InterruptedException {
		
	    WebDriver dr = new ChromeDriver();
		//WebDriver dr1= new FirefoxDriver();
		//WebDriver dr2= new InternetExplorerDriver();
		//WebDriver dr3 = new SafariDriver();
		//dr.get("https://www.youtube.com/");
		//dr.get("https://www.goggle.com/");
		String s="https://www.youtube.com/";
		//dr.get(s);
		dr.get("https://www.youtube.com/");
		dr.manage().window().maximize();
		//dr.manage().window().minimize();
		Thread.sleep(8000);
		System.out.println(dr.getTitle());
		dr.close();
		
	}

}
