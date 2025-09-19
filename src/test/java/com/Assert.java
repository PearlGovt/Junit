package com;

import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class Assert {
	@BeforeEach
	public void before() {
		System.out.println("Before Test Start");
	}
	@Test
	public void Equals() {
		assertEquals(10,8+2);
	}
	@Test
	public void notEqual() {
		assertNotEquals(10,5);
	}
	@Test
	public void Same() {
		String name = "JAVA";
		String name1 = "JAVA";
		assertSame(name,name1);
	}
	@Test
	public void notSame() {
		String name = new String("JAVA");
		String name1 = new String("JAVA");
		assertNotSame(name,name1);
	}
	@Test
	public void True () {
		assertTrue(50 > 30);
	}
	@Test
	public void False() {
		assertFalse(20 >40);
	}
	@Test 
	public void Null() {
		String a = null;
		assertNull(a);
	}
	@Test
	public void NotNull() {
		String name = "Muthu";
		assertNotNull(name);
	}
	@Test
	public void ArrayEquals() {
		int[] num1 = {5,10,15,20};
		int[] num2 = {5,10,15,20};
		assertArrayEquals(num1,num2);
	}
	@AfterEach
	public void after() {
		System.out.println("After Test End");
	}
	
}
