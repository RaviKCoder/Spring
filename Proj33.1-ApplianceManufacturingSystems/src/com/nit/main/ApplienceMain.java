package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.ApplianceFactory;
import com.nit.sbean.Applience;

public class ApplienceMain {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
	     ApplianceFactory af = ctx.getBean(ApplianceFactory.class);
	     Applience applience = af.getApplience("rf");
	     applience.manufacture();
	}
}
