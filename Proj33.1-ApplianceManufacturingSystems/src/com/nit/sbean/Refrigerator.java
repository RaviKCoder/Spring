package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("rf")
public class Refrigerator implements Applience{

	@Override
	public void manufacture() {
		System.out.println("Manufacturing Refrigerator with inverter technology.\r\n"
				+ "");
		
	}

}
