package org.sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class thirdsel {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Kavitha S\\eclipse-workspace\\selenium\\Test sel\\Resource\\chromedriver.exe");
		WebDriver Bhuv = new ChromeDriver();
		Bhuv.manage().window().maximize();
		Thread.sleep(2000);
		Bhuv.get("https://www.zomato.com/chennai/restaurants");
		Thread.sleep(2000);
		WebElement pizza = Bhuv.findElement(By.xpath("//p[contains(text(),'Sushi, Asian, Pizza, Pasta, Japanese, Desserts, Beverages, Alcoholic Beverages')]"));
		pizza.click();
		
		
	}

}
