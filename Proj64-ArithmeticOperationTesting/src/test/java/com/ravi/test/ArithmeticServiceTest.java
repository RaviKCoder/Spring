package com.ravi.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ravi.service.ArithmeticService;

public class ArithmeticServiceTest {
	
	public static ArithmeticService as;
	
	@BeforeAll
	public static void setUpOnce() {
		 as=new ArithmeticService();
	}
	
	@BeforeEach
	public void beforeTest() {
		System.out.println("ArithmeticServiceTest.setUp()");
	}
	
	@Test
	public void testAddWithPositiveNumber() {
		int a=10;
		int b=5;
		int expected=15;
		int actual = as.add(a, b);
		assertEquals(expected, actual);
		
	}
	
	
	@Test
	public void testAddWithNegativeNumber() {
		int a=-10;
		int b=-20;
		int expected=-30;
		int actual = as.add(a, b);
		assertEquals(expected, actual);
		
	}
	
	
	@Test
	public void testAddWithPositiveAndNegativeNumber() {
		int a=10;
		int b=-20;
		int expected=-10;
		int actual = as.add(a, b);
		assertEquals(expected, actual);
		
	}
	
	@Test
	public void testAddWithZero() {
		int a=0;
		int b=0;
		int expected=0;
		int actual = as.add(a, b);
		assertEquals(expected, actual);
		
	}
	
	
	
	@Test
	public void testSubtractWithPositiveNumber() {
		int a=10;
		int b=3;
		int expected=7;
		int actual = as.subtract(a, b);
		assertEquals(expected, actual);
		
	}
	
	
	@Test
	public void testSubtractWithNegativeNumber() {
		int a=-10;
		int b=-20;
		int expected=10;
		int actual = as.subtract(a, b);
		assertEquals(expected, actual);
		
	}
	
	@Test
	public void testSubtractWithZero() {
		int a=0;
		int b=0;
		int expected=0;
		int actual = as.subtract(a, b);
		assertEquals(expected, actual);
		
	}
	
	
	@Test
	public void testMultiplyWithPositive() {
		int a=4;
		int b=6;
		int expected=24;
		int actual = as.multiply(a, b);
		assertEquals(expected, actual);
		
	}
	
	
	
	@Test
	public void testMultiplyWithZero() {
		int a=0;
		int b=0;
		int expected=0;
		int actual = as.multiply(a, b);
		assertEquals(expected, actual);
		
	}
	
	

	@Test
	public void testMultiplyWithPositiveAndNegative() {
		int a=10;
		int b=-5;
		int expected=-50;
		int actual = as.multiply(a, b);
		assertEquals(expected, actual);
		
	}
	
	
	@Test
	public void testDivideWithValid() {
		double a=20;
		double b=4;
		double expected=5;
		double actual = as.divide(a, b);
		assertEquals(expected, actual);
		
	}
	
	@Test
	public void testDivideWithInvalid() {
		assertThrows(IllegalArgumentException.class, ()->{
			as.divide(10, 0);
		});
	}
	

	@AfterEach
	public void afterTest() {
		System.out.println("ArithmeticServiceTest.tearDown()");
	}
	
	@AfterAll
	public static void tearDownOnce() {
		as=null;
	}
}
