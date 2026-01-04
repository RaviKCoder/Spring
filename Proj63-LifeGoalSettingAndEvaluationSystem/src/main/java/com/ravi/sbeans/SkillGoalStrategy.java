package com.ravi.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("skillGoalStrategy")
public class SkillGoalStrategy implements GoalStrategy{
	
	@Value("${skill.targetHours}")
	double targetHours;
	
	@Value("${skill.weeklyHoursPlanned}")
	int weeklyHoursPlanned;
	
	@Value("${skill.skillName}")
	String skillName;
	
	@Override
	public String evaluateGoalProgress(GoalData data) {
		double progress=((data.getWorkDone()/targetHours)*100);
		return "Selected Strategy: SKILL GOAL\n"+"Progress: "+(int)progress+"%\n"+"Keep praticing consistency!";
	}
}
