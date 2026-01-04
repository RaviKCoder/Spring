package com.ravi.sbeans;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ManagementPlacementStrategy implements PlacementStrategy{

	@Value("${mgmt.minCgpa}")
    double minCgpa;

	@Value("${mgmt.requiredSkills}")
	List<String> requiredSkills;

	@Value("${mgmt.baseSalary}")
	double baseSalary;
	
	@Override
	public String recommendPlacement(Student student) {
		System.out.println("Selected Strategy: Management Placement");
		System.out.println("Eligible: "+(minCgpa>=6.5 ?"Yes":"No"));
		System.out.println("Recommended Salary :"+baseSalary);
		System.out.println("Required Skills: "+requiredSkills);
		return student.toString();
	}

}
