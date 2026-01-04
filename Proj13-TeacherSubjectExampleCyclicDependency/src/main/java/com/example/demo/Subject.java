package com.example.demo;

public class Subject {
Teacher teacher;
String subName;

public void setTeacher(Teacher teacher) {
	this.teacher = teacher;
}


public void setSubName(String subName) {
	this.subName = subName;
}

public void showSubjectInfo() {
	System.out.println("Subject is handled by: "+teacher.name);
}
}
