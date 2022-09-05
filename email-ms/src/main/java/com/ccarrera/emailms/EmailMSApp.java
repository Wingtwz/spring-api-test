package com.ccarrera.emailms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EmailMSApp {
	public static void main(String[] args) {
		SpringApplication.run(EmailMSApp.class, args);
	}
}
