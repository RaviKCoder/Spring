package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("goalService")
public class GoalService {

	@Autowired
	@Qualifier("gService")
	GoalStrategy goalStrategy;
	
	public String getEvaluation(GoalData data) {
		return goalStrategy.evaluateGoalProgress(data);
		
	}

}
