package com.example.myproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling @SpringBootApplication(scanBasePackages = "com.example.myproject")
public class Main {
	public static void main(String[] args) {
		SpringApplication.run(Main.class, args);
	}
}
