package com.ajay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SpringNotificationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringNotificationServiceApplication.class, args);
	}

}
