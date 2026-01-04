package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.FileSystemXmlApplicationContext;

@SpringBootApplication
public class StudentCourseExampleUsingConstructorInjectionApplication {

	public static void main(String[] args) {
		FileSystemXmlApplicationContext ac=new FileSystemXmlApplicationContext("src\\main\\resources\\applicationContext.xml");
		Student student = (Student)ac.getBean("stu");
		
		student.displayStudentInfo();
	}
}
