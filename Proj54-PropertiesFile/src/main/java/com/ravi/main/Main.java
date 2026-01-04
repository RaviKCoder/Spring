package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.Application;

public class Main {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			Application application = ac.getBean(Application.class);
			System.out.println(application);
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
