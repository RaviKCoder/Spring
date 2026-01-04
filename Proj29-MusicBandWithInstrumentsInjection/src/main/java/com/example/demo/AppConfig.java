package com.example.demo;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {

	
	@Bean
	Instrument instrument1() {
		Instrument instrument=new Instrument("Guitar", "String");
		return instrument;
	}
	
	@Bean
	Instrument instrument2() {
		Instrument instrument=new Instrument("Drums", "Percussion");
		return instrument;
	}
	
	
	@Bean
	Instrument instrument3() {
		Instrument instrument=new Instrument("Keyboard", "Electronic");
		return instrument;
	}
	
	
	@Bean
	MusicBand musicBand() {
		MusicBand musicBand=new MusicBand("RockNation", List.of(instrument1(),instrument2(),instrument3()));
		return musicBand;
	}	
}
