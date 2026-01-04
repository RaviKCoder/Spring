package com.ravi.cnfg;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.ravi.sbeans.FinancialGoalStrategy;
import com.ravi.sbeans.FitnessGoalStrategy;
import com.ravi.sbeans.GoalStrategy;
import com.ravi.sbeans.SkillGoalStrategy;

@Configuration
@ComponentScan("com.ravi")
@PropertySource("com/ravi/commons/info.properties")
public class AppConfig {

@Value("${goal.type}")	
String type;

@Bean("gService")
GoalStrategy goalStrategy() {
	if(type.equalsIgnoreCase("skill")) {
		return new SkillGoalStrategy();
	}
	else if(type.equalsIgnoreCase("Financial")) {
		return new FinancialGoalStrategy();
	}
	else if(type.equalsIgnoreCase("Fitness")) {
		return new FitnessGoalStrategy();
	}
	else {
		throw new IllegalArgumentException("Invalid argument");
	}
}	
}
