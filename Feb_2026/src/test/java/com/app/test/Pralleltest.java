package com.app.test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.base.Base;

public class Pralleltest extends Base {
	@Parameters({"Browser"})
	@Test
	public void Browserlaunch(String Browser) {
		
		System.out.println(Thread.currentThread().getId());
		if(Browser.equals("Chrome")) {
			driver = new ChromeDriver();
			driver.get("https://www.google.com");
		}
			else if(Browser.equals("Edge")) {
				driver = new EdgeDriver();
				driver.get("https://www.google.com");
				 
		}
		
		
	}
	

}
