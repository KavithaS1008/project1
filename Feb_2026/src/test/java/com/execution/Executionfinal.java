package com.execution;

import com.base.Base;
import com.pageexe.selectpagee;

public class Executionfinal extends selectpagee {
public static void main(String[] args) {
	Base.browserlaunch();
	Base.URLlaunch("https://adactinhotelapp.com/index.php");
	username();
	pass();
	button();
	locationoption();
	hotel();
	roomtype();
	noofroom();
	indate();
	outdate();
	adult();
	child();
	search();
	
	
}
}
