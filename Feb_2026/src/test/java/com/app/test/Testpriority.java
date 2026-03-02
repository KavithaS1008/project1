package com.app.test;

import org.testng.annotations.Test;

public class Testpriority {
	@Test(priority = -1)
	public void User() {
		System.out.println("User");
	}
	@Test(priority = -2)
	public void Pass() {
		System.out.println("Pass");
	}
	@Test(priority = -3)
	public void Login() {
		System.out.println("Login");
	}
}
