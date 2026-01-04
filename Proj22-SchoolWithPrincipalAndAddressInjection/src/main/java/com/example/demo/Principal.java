package com.example.demo;

public class Principal {
	String name;
	int experience;
	
	public void setName(String name) {
		this.name = name;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}

	public void showPrincipalInfo() {
		System.out.println("Principal: "+name+" ("+experience+" years of experience)");
	}
}
