package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {
	
	@Bean
	Principal principal()
	{
		Principal p=new Principal();
		p.setName("Dr. Anil Kumar");
		p.setExperience(4);
		return p;
	}
	
	@Bean
	Address address() {
		Address a=new Address();
		a.setCity("Hyderabad");
		a.setState("Telangana");
		return a;
	}
	
	@Bean
	School school(){
		School s=new School();
		s.setSchoolName("Sunshine High School");
		s.setPrincipal(principal());
		s.setAddress(address());
		return s;
		
	}
}
