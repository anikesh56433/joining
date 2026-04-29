package com.backend.day2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class Day2Application {

	public static void main(String[] args) {
		SpringApplication.run(Day2Application.class, args);
        System.out.println("Hello Anikesh ");
	}
}
