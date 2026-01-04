package com.example.demo;

public class Company {
Department dept1;
Department dept2;
Department dept3;

public void setDept1(Department dept1) {
	this.dept1 = dept1;
}
public void setDept2(Department dept2) {
	this.dept2 = dept2;
}
public void setDept3(Department dept3) {
	this.dept3 = dept3;
}

public void showDepartments() {
	System.out.println("Department1 Name: "+dept1.deptName+", ID: "+dept1.deptId);
	System.out.println("Department2 Name: "+dept2.deptName+", ID: "+dept2.deptId);
	System.out.println("Department3 Name: "+dept3.deptName+", ID: "+dept3.deptId);
}

}
