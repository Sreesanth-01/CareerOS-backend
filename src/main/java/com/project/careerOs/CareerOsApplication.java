package com.project.careerOs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching 
public class CareerOsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CareerOsApplication.class, args);
	}

}
