package com;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class UseCalci {
	Calci c = new Calci();
	@Before
	public void before() {
		System.out.println("Test is going to Start");
	}
	@Test
	public void addition() {
		System.out.println(c.add());
	}
	@Test
	public void substraction() {
		System.out.println(c.subtract(80,40));
	}
	@Test
	public void multification() {
		System.out.println(c.multiply());
	}
	@Test
	public void division () {
		System.out.println(c.divide(50,2));
	}
	@After
	public void after() {
		System.out.println("Test Successfully Passed");
	}
	
}



