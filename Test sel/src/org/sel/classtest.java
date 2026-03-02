package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class classtest {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
		WebDriver kk = new ChromeDriver();
//		kk.manage().window().maximize();
		Thread.sleep(2000);
//		kk.get("https://www.flipkart.com/account/login?ret=/");
		Thread.sleep(2000);
		kk = new ChromeDriver(new ChromeOptions().addArguments("--start-maximized"));
		kk.get("https://www.flipkart.com/search?q=electrocnic&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off");
		Thread.sleep(2000);
		WebElement element = kk.findElement(By.xpath("//div[text()='5. NIPTRON Electronic Digital ...']"));
		JavascriptExecutor js = (JavascriptExecutor)kk;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		Thread.sleep(2000);
		WebElement topelement = kk.findElement(By.xpath("//a[text()='Misuhrobir Electronic Kitchen Scale 10Kg Weighing Scale']"));
		js.executeScript("arguments[0].scrollIntoView(true);", topelement);
		
	
	}

}
