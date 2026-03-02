package com.app.test;

public class Parllelexe {
	public static void main(String[] args) {
		A a= new A();
        BB b = new BB();
        a.test1();
        b.start();
        

	}

}
class A {
	public void test1() {
		System.out.println(Thread.currentThread().getId());
		System.out.println("test1");
	}
}
	
class BB extends Thread {
	public void run() {
		System.out.println(Thread.currentThread().getId());
		System.out.println("test2");
	}
}

