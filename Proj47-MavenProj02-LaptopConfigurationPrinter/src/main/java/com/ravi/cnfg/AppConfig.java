package com.ravi.cnfg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.ravi.sbeans.Laptop;

@Configuration
@ComponentScan(basePackages = "com.ravi.sbeans")
public class AppConfig {

	@Bean
	Laptop laptop() {
		Laptop laptop=new Laptop("Dell", "Intel i7", "16 GB");
		
		return laptop;
		
	}
}
