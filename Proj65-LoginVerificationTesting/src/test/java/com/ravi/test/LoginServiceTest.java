package com.ravi.test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.ravi.service.LoginService;

public class LoginServiceTest {
	
	public static LoginService ls;
	
	@BeforeAll
	public static void setUpOnce() {
		System.out.println("LoginServiceTest.setUpOnce()");
		ls=new LoginService();
	}
	
	@BeforeEach
	public void setUp() {
		System.out.println("LoginServiceTest.setUp()");
	}
	
	@Test
	public void testWithValidLogin() {
		System.out.println("LoginServiceTest.testWithValidLogin()");
		String username="admin";
		String password="password123";
		assertTrue(ls.authenticate(username, password));
	}
	
	@Test
	public void testWithInvalidLogin() {
		System.out.println("LoginServiceTest.testWithInvalidLogin()");
		String username="user";
		String password="admin123";
		assertFalse(ls.authenticate(username, password));
	}
	
	
	@AfterEach
	public void tearDown() {
		System.out.println("LoginServiceTest.tearDown()");
	}
	
	@AfterAll
	public static void tearDownOnce() {
		System.out.println("LoginServiceTest.tearDownOnce()");
		ls=null;
	}
}
