package com.app.test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testann {
	
	@BeforeSuite
	public void beforesuite() {
		System.out.println("Beforesuite");
		
	}
	@AfterSuite
	public void aftersuite() {
		System.out.println("aftersuite");
	}
	@BeforeTest
	public void Beforetest() {
		System.out.println("Beforetest");
	}
	@AfterTest
	public void Aftertest() {
		System.out.println("Aftertest");
	}
	
	@BeforeClass
	public void Beforeclass() {
		System.out.println("Beforeclass");
		
	}
	@AfterClass
	public void Afterclass() {
		System.out.println("Afterclass");
		
	}

	@BeforeMethod
	public void Beforemethod() {
		System.out.println("Beforemethod");
	}
	@AfterMethod
	public void Aftermethod() {
		System.out.println("aftermethod");
	}
	@Test
	public void test() {
		System.out.println("test");
	}
}


