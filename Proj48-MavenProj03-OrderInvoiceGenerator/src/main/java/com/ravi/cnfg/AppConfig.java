package com.ravi.cnfg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.ravi.sbeans.Product;

@Configuration
@ComponentScan(basePackages = "com.ravi.sbeans")
public class AppConfig {

	@Bean
	Product product() {
		Product product=new Product("Laptop", 50000, 2);
		return product;
	}
}
