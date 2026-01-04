package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.Retailer;

public class Main {	
	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			Retailer retailer = ac.getBean(Retailer.class);
			retailer.showSimInfo();
		}catch(Exception e) {
			e.printStackTrace();
		}
	
}
}
