package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.Library;

public class Main {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			Library library = ac.getBean(Library.class);
			library.displayLibraryInfo();
			//System.out.println(library);
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
