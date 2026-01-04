package com.ravi.service;

public class ArithmeticService {

	public int add(int a, int b) {
		return a+b;	
	}
	
	public int subtract(int a, int b) {
		return a-b;
	}
	
	public int multiply(int a, int b) {
		return a*b;
	}
	
	public double divide(double a, double b) {
		if(b==0) {
			throw new IllegalArgumentException("Divisor can't be zero");
		}
		return a/b;
	}
}
