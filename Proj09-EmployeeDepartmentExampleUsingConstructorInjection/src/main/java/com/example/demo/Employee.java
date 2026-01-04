package com.example.demo;

public class Employee {
int empId;
String empName;
Department department;

public Employee(int empId, String empName, Department department) {
	super();
	this.empId = empId;
	this.empName = empName;
	this.department = department;
}

public void showEmployeeInfo() {
	System.out.println("Employee ID: "+empId);
	System.out.println("Employee Name: "+empName);
	System.out.println("Department Name: "+department.deptName);
	System.out.println("Department Id: "+department.deptId);
}
}
