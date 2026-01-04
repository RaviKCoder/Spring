package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.StorageManager;

public class Main {
	public static void main(String[] args) {
	try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
		StorageManager storageManager = ac.getBean(StorageManager.class);
		storageManager.giveStorage("abc.pdf");
	}catch(Exception e) {
		e.printStackTrace();
	}
}
}
