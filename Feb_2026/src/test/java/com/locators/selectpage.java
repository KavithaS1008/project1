package com.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class selectpage extends loginpage {
	public static WebElement location() {
		return driver.findElement(By.id("location"));
		
	}
	public static WebElement Hotels() {
		return driver.findElement(By.id("hotels"));
}
	public static WebElement Roomtype() {
		return driver.findElement(By.id("room_type"));
}
	public static WebElement Roomtype2() {
		return driver.findElement(By.id("room_nos"));
}
	public static WebElement checkin() {
		return driver.findElement(By.id("datepick_in"));
}
	public static WebElement checkout() {
		return driver.findElement(By.id("datepick_out"));	
}
	public static WebElement Adults() {
		return driver.findElement(By.id("adult_room"));	
}
	public static WebElement Children() {
		return driver.findElement(By.id("child_room"));
		
}
	public static WebElement submit() {
		return driver.findElement(By.id("Submit"));
	
}
}