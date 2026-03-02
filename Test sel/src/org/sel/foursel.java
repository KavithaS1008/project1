package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class foursel {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
		WebDriver kk = new ChromeDriver();
		kk.manage().window().maximize();
		Thread.sleep(2000);
		kk.get("https://www.zepto.com/?srsltid=AfmBOorX8Sxy0ZZPA6OS3TZcvokjEhvJermQ80e5uzWWk8RpCFfEa3qc");
		Thread.sleep(2000);
		WebElement home = kk.findElement(By.xpath("(//*[starts-with(text(),'Home')])[1]"));
		home.click();
		
	}

}
