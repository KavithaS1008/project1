package com.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base;

public class loginpage extends Base {
	public static WebElement Username() {
		return driver.findElement(By.id("username"));
	}
	public static WebElement Password() {
		return driver.findElement(By.id("password"));
	}
	public static WebElement loginbutton() {
		return driver.findElement(By.id("login"));
	}
}
