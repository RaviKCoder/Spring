package com.ravi.sbeans;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainPlacement {

	public static void main(String[] args) {
		
		try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);){
			ServicePlacement sp = ctx.getBean(ServicePlacement.class);
			sp.detrails(new Student("Ravi", "101"));
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
