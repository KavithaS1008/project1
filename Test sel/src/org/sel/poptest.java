package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class poptest {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver","C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
		WebDriver kk = new ChromeDriver();
		kk.get("https://www.passportindia.gov.in/psp");
		kk.manage().window().maximize();
		kk.findElement(By.xpath("//button[@aria-label='Close']")).click();
		
		
	}

}
