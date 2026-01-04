package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {

	@Bean
		Department department() {
		Department department=new Department();
		department.setDeptId(111);
		department.setDeptName("IT");
		return department;
	}
	
	
	@Bean
	Address address() {
		Address address=new Address();
		address.setCity("Pune");
		address.setCountry("India");
		return address;
	}
	
	@Bean
	Employee employee() {
		Employee employee=new Employee();
		employee.setEmpId(101);
		employee.setEmpName("Rohit Sharma");
		employee.setDepartment(department());
		employee.setAddress(address());
		return employee;
	}
}
