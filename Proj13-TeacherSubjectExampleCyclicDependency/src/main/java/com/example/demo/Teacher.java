package com.example.demo;

public class Teacher {
 Subject subject;
 String name;

 public void setSubject(Subject subject) {
	this.subject = subject;
 }

 public void setName(String name) {
	this.name = name;
 }

 public void showTeacherInfo() {
	System.out.println("Teacher teaches :"+subject.subName);
	subject.showSubjectInfo();
 }
}
