package com.app.test;

import org.testng.annotations.Test;

public class Parllelmethod {
	@Test
	public void User() {
		System.out.println(Thread.currentThread().getId());
		System.out.println("User");
	}
	@Test
	public void Pass() {
		System.out.println(Thread.currentThread().getId());
		System.out.println("Pass");
	}
	@Test
	public void Login() {
		System.out.println(Thread.currentThread().getId());
		System.out.println("Login");
	}

}
