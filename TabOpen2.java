package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabOpen2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver wb=new ChromeDriver();
		wb.manage().window().maximize();
		
		String pw=wb.getWindowHandle();
		wb.get("https://www.google.com/");
		Thread.sleep(2000);
	
		
		wb.switchTo().newWindow(WindowType.TAB);
		String cw=wb.getWindowHandle();
		wb.get("https://www.gmail.com/");
		Thread.sleep(2000);
		
		wb.switchTo().newWindow(WindowType.TAB);
		String rw=wb.getWindowHandle();
		wb.get("https://www.youtube.com/");
		Thread.sleep(2000);
		wb.switchTo().window(cw);
		Thread.sleep(2000);
		wb.switchTo().window(pw);
		Thread.sleep(2000);
		wb.switchTo().window(rw);
		Thread.sleep(2000);
		
		wb.close();
	}

}
