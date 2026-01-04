package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class LibraryInformationAndManagementSystemApplication {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ac=new ClassPathXmlApplicationContext("SpringConfig.xml");
		Librarian librarian = ac.getBean("librn",Librarian.class);
		librarian.manageLibrary();	
	}
}
