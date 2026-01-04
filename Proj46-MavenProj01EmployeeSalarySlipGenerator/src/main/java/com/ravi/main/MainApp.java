package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.SalarySlipService;

public class MainApp {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
		SalarySlipService salarySlipService = ac.getBean(SalarySlipService.class);
		
		salarySlipService.generateSlip();
	}

}
