package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class MusicBandWithInstrumentsInjectionApplication {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
		MusicBand musicBand = ac.getBean("musicBand",MusicBand.class);
		musicBand.showBandDetails();
	}
}
