package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {

@Bean
Doctor doctor() {
	Doctor doctor=new Doctor("Dr. Meena Gupta", "Cardiologist");
	return doctor;
}

@Bean
Equipment equipment() {
	Equipment equipment=new Equipment("ECG Machine", 250000);
	return equipment;
}

@Bean
Hospital hospital() {
	Hospital hospital=new Hospital("City Care Hospital", doctor(), equipment());
	return hospital;
}	
}
