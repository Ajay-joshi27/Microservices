package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@ComponentScan(basePackages = {"com.ajay.scheduler","com.ajay.Service","com.example.demo"})
@EnableScheduling
public class SpringActiveMqServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringActiveMqServerApplication.class, args);
		{
			System.out.println("hlo world");
		}
	}

}
