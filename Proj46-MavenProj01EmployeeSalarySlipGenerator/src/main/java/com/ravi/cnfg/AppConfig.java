package com.ravi.cnfg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import com.ravi.sbeans.Employee;

@Configuration
@ComponentScan(basePackages = "com.ravi.sbeans")
public class AppConfig {
	
	@Bean
	Employee employee() {
		Employee employee=new Employee(111, "Ravi", 49100.0, 500.0,400.0, 10.0);
		return employee;
	}
}
