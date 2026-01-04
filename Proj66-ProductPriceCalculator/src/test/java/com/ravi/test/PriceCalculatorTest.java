package com.ravi.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ravi.service.PriceCalculator;

public class PriceCalculatorTest {
	
	public static PriceCalculator pc;
	
	@BeforeAll
	public static void  setUpOnce() {
		System.out.println("PriceCalculatorTest.setUpOnce()");
		pc=new PriceCalculator();
	}
	
	@BeforeEach
	public void beforeTest() {
		System.out.println("PriceCalculatorTest.beforeTest()");
	}
	
	
	@Test
	public void testWithValid() {
		System.out.println("PriceCalculatorTest.testWithValid()");
		double basePrice=500.0;
		double taxPercentage=10.0;
		double expected=550.0;
		double actual = pc.calculateFinalPrice(basePrice, taxPercentage);
		assertEquals(expected, actual);
	}
	
	@Test
	public void testWithInvalid() {
		System.out.println("PriceCalculatorTest.testWithInvalid()");
		double basePrice=-500.0;
		double taxPercentage=10.0;
		assertThrows(IllegalArgumentException.class, ()->{
			pc.calculateFinalPrice(basePrice, taxPercentage);
		});
	}
	
	@Test
	public void testWithDiscountApplicable() {
		System.out.println("PriceCalculatorTest.testWithDiscountApplicable()");
		double amount=550;
		assertTrue(pc.isDiscountApplicable(amount));
	}
	
	@Test
	public void testWithDiscountNotApplicable() {
		System.out.println("PriceCalculatorTest.testWithDiscountNotApplicable()");
		double amount=400;
		assertFalse(pc.isDiscountApplicable(amount));
	}
	
	
	
	
	@AfterEach
	public void afterTest() {
		System.out.println("PriceCalculatorTest.afterTest()");
	}
	
	@AfterAll
	
	public static void tearDownOnce() {
		System.out.println("PriceCalculatorTest.tearDownOnce()");
		pc=null;
	}
	
	
}
