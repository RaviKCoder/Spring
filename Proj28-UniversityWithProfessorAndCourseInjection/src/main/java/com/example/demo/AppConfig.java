package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {

	@Bean
	Professor professor() {
		Professor professor=new Professor("Dr. Suresh Iyer", 15);
		return professor;
	}
	
	
	@Bean
	Course course() {
		Course course=new Course("Data Science", 6);
		return course;
	}
	
	
	@Bean
	University university() {
		University university=new University("National Institute of Technology", professor(), course());
		return university;
	}
}
