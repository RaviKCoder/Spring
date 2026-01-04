package com.example.demo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class EmployeeProjectManagementSystemApplication {

	public static void main(String[] args) {
		try(ClassPathXmlApplicationContext ac=new ClassPathXmlApplicationContext("SpringConfig.xml");){
			Company company = ac.getBean("comp",Company.class);
			company.showCompanyInfo();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}
