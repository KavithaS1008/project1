package com.app.test;

import org.testng.annotations.Test;

public class Testgrup2 {
	@Test(groups = {"smoke"})
	public void Test4() {
		System.out.println("Test4");
	}
	@Test
	public void Test5() {
		System.out.println("Test5");
	}
	@Test
	public void Test6() {
		System.out.println("Test6");
	}

}
