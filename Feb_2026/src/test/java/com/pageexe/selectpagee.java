package com.pageexe;

import com.base.Base;

public class selectpagee extends loginpagedata {
public static void locationoption() {
	Base.select(location(), "Sydney");
}
public static void hotel() {
	Base.select(Hotels(), "Hotel Creek");
}
public static void roomtype() {
	Base.select(Roomtype(), "Double");
}
public static void noofroom() {
	Base.select(Roomtype2(), "2");
}
public static void indate() {
	Base.clear(checkin());
	Base.sendkey(checkin(), "14/02/2026");
}
public static void outdate() {
	Base.clear(checkout());
	Base.sendkey(checkout(), "15/02/2026");
}
public static void adult() {
	Base.select(Adults(), "2");
}
public static void child() {
	Base.select(Children(), "1");
}
public static void search() {
Base.button(submit());
}
}

