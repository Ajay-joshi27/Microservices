package com.example.demo;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
@Component
public class ConsumerMQ {

	@JmsListener(destination = "${my.app.desti-name}")
	public void consume(String data) {
		System.out.println("data from consumer =="+ data);
	}
	
}
