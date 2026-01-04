package com.ravi.service;

public class EmployeeValidator {
	public boolean isValidName(String name) {
	    if (name == null || name.trim().isEmpty()) {
	        return false;
	    }else {
	    	return true;
	    }    
	}
	
	public boolean isValidSalary(double salary) {
		if(salary>=10000.0) {
			return true;
		}
		return false;
	}
}
