package com.ravi.main;

import java.lang.ModuleLayer.Controller;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.LearningController;

public class Main {
	
 public static void main(String[] args) {
	 AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
	 LearningController learningController = ac.getBean(LearningController.class);
	 learningController.enrollJavaCourse();
	 learningController.enrollPythonCourse();
	 learningController.enrollDataScienceCourse();
}
}
