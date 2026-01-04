package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {

	
	@Bean
	Department department1() {
		Department department=new Department();
		department.setDeptId(101);
		department.setDeptName("IT");
		return department;
	}
	
	@Bean
	Department department2() {
		Department department=new Department();
		department.setDeptId(102);
		department.setDeptName("HR");
		return department;
	}
	
	@Bean
	Department department3() {
		Department department=new Department();
		department.setDeptId(103);
		department.setDeptName("Finance");
		return department;
	}
	
	@Bean
	Company company() {
		Company company=new Company();
		List<Department> list=new ArrayList<>();
		list.add(department1());
		list.add(department2());
		list.add(department3());
		company.setDepartments(list);
		return company;
	}
}
