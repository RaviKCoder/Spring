package com.example.demo;

public class Department {
	int deptId;
	String deptName;
	
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	
	public void  showDepartment() {
		System.out.println("Department: "+deptName);
	}
}
