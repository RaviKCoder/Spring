package com.ravi.sbeans;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("student")
public class Student {

	
	@Value("${student.name}")
	String name;
	
	@Value("${student.marks}")
	int marks[];
	
	
	@Autowired
	@Qualifier("selectedGrading")
	IGradingSystem iGradingSystem;
	
	public void showResult() {
		System.out.println("Student Name: "+name);
		System.out.println("Student Marks: "+Arrays.toString(marks));
		String grade=iGradingSystem.calculateGrade(marks);
		System.out.println("Final Grade: "+grade);
	}


}
