package com.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Base {
public static WebDriver driver;
	public static void browserlaunch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	public static void URLlaunch(String URL) {
		driver.get(URL);	
	}
	public static void sendkey(WebElement element,String value) {
		element.sendKeys(value);
	}
	
	public static void button(WebElement element) {
		element.click();
	}
	public static void clear(WebElement element) {
		element.clear();
	}
	public static void select(WebElement element, String value) {
		Select selectoption =new Select(element);
		selectoption.selectByValue(value);
	}
	

}
