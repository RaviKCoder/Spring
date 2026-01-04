package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.InvoiceService;

public class Main {

	public static void main(String[] args) {
		
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			InvoiceService invoiceService = ac.getBean(InvoiceService.class);
			invoiceService.printInvoice();
		}catch(Exception e) {
			e.printStackTrace();
		}	
	}
}
