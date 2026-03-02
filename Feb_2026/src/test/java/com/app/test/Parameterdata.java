package com.app.test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterdata {
	@Parameters ({"username","password"})
	@Test
	public void browser( String user ,String pass ) {
    	System.out.println(user);
    	System.out.println(pass);
    	
    }
}
