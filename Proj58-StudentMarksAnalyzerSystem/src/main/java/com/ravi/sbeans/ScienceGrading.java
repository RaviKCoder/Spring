package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("science")
public class ScienceGrading implements IGradingSystem{

	@Override
	public String calculateGrade(int[] marks) {
		int totalMarks=0;
		for(int mark:marks)
		{
			totalMarks=totalMarks+mark;
		}
		int average=totalMarks/marks.length;
		if(average>90) {
			return "A+";
		}
		else if(average>=75 && average<=90) {
			return "A";
		}
		else if(average>=60 && average<=74) {
			return "B";
		}
		else if(average>=40 && average<=59) {
			return "C";
		}
		else {
			return "Fail";
		}
		
	}

}
