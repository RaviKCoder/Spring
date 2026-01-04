package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.FileSystemXmlApplicationContext;

@SpringBootApplication
public class OnlineShoppingSystemUsingConstructorInjectionApplication {

	public static void main(String[] args) {
		FileSystemXmlApplicationContext ac=new FileSystemXmlApplicationContext("src\\main\\resources\\applicationContext.xml");
		OnlineStore os = (OnlineStore)ac.getBean("ons");
		os.generateInvoice();
		System.out.println("Thank you for shopping with us!");
	}

}
