package com.ravi.sbeans;

import org.springframework.stereotype.Component;

@Component("commerce")
public class CommerceGrading implements IGradingSystem{

	@Override
	public String calculateGrade(int[] marks) {
		int totalMarks=0;
		for(int mark:marks)
		{
			totalMarks=totalMarks+mark;
		}
		int average=totalMarks/marks.length;
		
		if(average>85) {
			return "A+";
		}
		else if(average>=70 && average<=84) {
			return "A";
		}
		else if(average>=55 && average<=69) {
			return "B";
		}
		else if(average>=35 && average<=54) {
			return "C";
		}
		else {
			return "Fail";
		}
		
	}

}
