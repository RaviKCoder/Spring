package com.ravi.test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ravi.service.EmployeeValidator;

public class EmployeeValidatorTest {
	
	public static EmployeeValidator ev;
	
	@BeforeAll
	public static void setUpOnce() {
		System.out.println("EmployeeValidatorTest.setUpOnce()");
		ev=new EmployeeValidator();
	}
	
	@BeforeEach
	public void setUp() {
		System.out.println("EmployeeValidatorTest.setUp()");
	}
	
	@Test
	public void testIsValidNameWithValid() {
		System.out.println("EmployeeValidatorTest.testWithValid()");
		String name="Ravi";
		assertTrue(ev.isValidName(name));
	}
	
	@Test
	public void testIsValidNameWithInvalid() {
		System.out.println("EmployeeValidatorTest.testWithInvalid()");
		String name=null;
		assertFalse(ev.isValidName(name));
	}
	
	@Test
	public  void testIsValidSalaryWithValid() {
		System.out.println("EmployeeValidatorTest.testIsValidSalaryWithValid()");
		double salary=15000.0;
		assertTrue(ev.isValidSalary(salary));
	}
	
	@Test
	public  void testIsValidSalaryWithInValid() {
		System.out.println("EmployeeValidatorTest.testIsValidSalaryWithInValid()");
		double salary=9000.0;
		assertFalse(ev.isValidSalary(salary));
	}
	
	@AfterEach
	public void tearDown() {
		System.out.println("EmployeeValidatorTest.tearDown()");
	}
	
	@AfterAll
	public static void tearDownOnce() {
		System.out.println("EmployeeValidatorTest.tearDownOnce()");
		ev=null;
	}
}
