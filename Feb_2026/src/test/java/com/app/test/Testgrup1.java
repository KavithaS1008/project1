package com.app.test;

import org.testng.annotations.Test;

public class Testgrup1 {
	@Test(groups = {"smoke"})
	public void Test1() {
		System.out.println("Test1");
	}
	@Test
	public void Test2() {
		System.out.println("Test2");
	}
	@Test
	public void Test3() {
		System.out.println("Test3");
	}

}
