package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("netBankingPayment")
public class NetBankingPayment implements IPayment{

	@Override
	public String pay(double amount) {
		
		return "Payment of "+amount+" made via NetBanking Payment";
	}

}
