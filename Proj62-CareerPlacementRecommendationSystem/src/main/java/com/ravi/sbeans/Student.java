package com.ravi.sbeans;

public class Student {

	String sname;

	String srollno;

	public Student(String sname, String srollno) {
		super();
		this.sname = sname;
		this.srollno = srollno;
		
	}

	@Override
	public String toString() {
		return "Student [sname=" + sname + ", srollno=" + srollno + "]";
	}

}
