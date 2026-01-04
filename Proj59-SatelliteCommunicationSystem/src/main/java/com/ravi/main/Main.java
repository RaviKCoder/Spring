package com.ravi.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.SatelliteControlCenter;

public class Main {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);){
			SatelliteControlCenter satelliteControlCenter = ac.getBean(SatelliteControlCenter.class);
			satelliteControlCenter.activateSatellite("India Station");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}
