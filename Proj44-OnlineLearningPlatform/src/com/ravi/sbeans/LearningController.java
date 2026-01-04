package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("learningController")
public class LearningController {
	
	@Autowired
	@Qualifier("javaCourse")
	Course course1;
	
	
	@Autowired
	@Qualifier("pythonCourse")
	Course course2;
	
	
	
	@Autowired
	@Qualifier("dataScienceCourse")
	Course course3;
	
	
	public void enrollJavaCourse() {
		System.out.println(course1.getCourseName());
	}

	public void enrollPythonCourse() {
		System.out.println(course2.getCourseName());
	}
	
	public void enrollDataScienceCourse() {
		System.out.println(course3.getCourseName());
	}


}
