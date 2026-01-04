package com.ravi.main;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.GoalData;
import com.ravi.sbeans.GoalService;

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter work done (amount saved / kg lost / hours spent): ");
		int workdone=sc.nextInt();
		AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
		try(sc;ac){
			GoalService goalService = ac.getBean(GoalService.class);
			String evaluation = goalService.getEvaluation(new GoalData(workdone));
			System.out.println(evaluation);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
