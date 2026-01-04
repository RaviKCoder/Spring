package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("financialGoalStrategy")
public class FinancialGoalStrategy implements GoalStrategy{

	@Value("${financial.targetAmount}")
	double targetAmount;
	
	@Value("${financial.monthlyRate}")
	int monthlyRate;
	
	@Value("${financial.deadlineMonths}")
	int deadlineMonths;
	
	@Override
	public String evaluateGoalProgress(GoalData data) {
		double progress=((data.getWorkDone()/targetAmount)*100);
		return "Selected Strategy: Financial Goal\n"+"Progress: "+(int)progress+"%\n"+"monthlyRate :"+monthlyRate;
	}

}
