package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.StorageManager;

public class Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
		StorageManager storageManager1 = ac.getBean(StorageManager.class);
		StorageManager storageManager2 = ac.getBean(StorageManager.class);
		
		storageManager1.save("My Documents");
		storageManager2.save("All Documents");
		
		System.out.println("storageManager1 hashCode: "+storageManager1.hashCode());
		System.out.println("storageManager2 hashCode: "+storageManager2.hashCode());

	}

}
