package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fifthsel {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
	WebDriver KR = new ChromeDriver();
	KR.manage().window().maximize();
	Thread.sleep(2000);
	KR.get("https://www.zepto.com/?srsltid=AfmBOooc60b9sJSdtX6wfliFn8seJ1vE-ExWmq3jOTwYe2rAJzTBDU-F");
	Thread.sleep(2000);
	WebElement home = KR.findElement(By.xpath("//span[text()='Toys' and  @class='c2zll']"));
	home.click();
	
	
}
}
