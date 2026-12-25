package com.ajay.scheduler;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ajay.Service.ProducerService;
@Component
public class MessageSchedulerr {
@Autowired
	private ProducerService service;

@Scheduled(cron = "*/5 * * * * *")
public void schedulemesage() {
	service.sendData("hlo my name is ajay"+LocalDateTime.now());
	System.out.println("data sent to MQ");
}
}

