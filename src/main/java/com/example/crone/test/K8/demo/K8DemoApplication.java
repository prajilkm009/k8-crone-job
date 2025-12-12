package com.example.crone.test.K8.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class K8DemoApplication implements CommandLineRunner {

	@Autowired
	SchedulerService service;

	public static void main(String[] args) {
		SpringApplication.run(K8DemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
     service.sendReport();
	}
}
