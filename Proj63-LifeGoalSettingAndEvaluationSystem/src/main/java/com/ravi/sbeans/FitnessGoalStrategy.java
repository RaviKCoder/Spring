package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("fitnessGoalStrategy")
public class FitnessGoalStrategy implements GoalStrategy{

	@Value("${fitness.targetWeightLoss}")
	double targetWeightLoss;
	
	@Value("${fitness.weeks}")
	int weeks;
	
	@Value("${fitness.intensityLevel}")
	String intensityLevel;
	
	@Override
	public String evaluateGoalProgress(GoalData data) {
		
		double progress=((data.getWorkDone()/targetWeightLoss)*100);
		return "Selected Strategy: Fitness Goal\n"+"Progress: "+(int)progress+"%\n"+"intensityLevel :"+intensityLevel;
	}

}
