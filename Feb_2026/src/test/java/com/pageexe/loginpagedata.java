package com.pageexe;

import com.base.Base;
import com.locators.selectpage;

public class loginpagedata extends selectpage {
public static void username() {
	Base.sendkey(Username(), "Kavithasugumaran");
}
public static void pass() {
	Base.sendkey(Password(), "123456");
	
}
public static void button() {
Base.button(loginbutton());
}
}
