package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("industrialBilling")
public class IndustrialBilling implements BillingStrategy{

	@Override
	public double calculateBill(double units) {
		
		return 10*units;
	}
}
