package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test2 {
        public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			Thread.sleep(2000);
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.passportindia.gov.in/psp");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@aria-label='Close']")).click();
//			driver.get("https://www.facebook.com/");
//			Thread.sleep(2000);
//		    driver.navigate().to("https://www.netflix.com/in/");
//		    Thread.sleep(2000);
//		    driver.navigate().to("https://www.flipkart.com/");
//		    Thread.sleep(2000);
//		    driver.navigate().back();
//		    Thread.sleep(2000);
//		    driver.navigate().back();
//		    Thread.sleep(2000);
//		    driver.navigate().forward();
//		    Thread.sleep(2000);
//		    driver.close();

        }
	}
	
	

