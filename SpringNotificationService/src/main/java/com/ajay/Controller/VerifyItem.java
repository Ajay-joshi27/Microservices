package com.ajay.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController

@RequestMapping("/api/orders")
public class VerifyItem {
	
	@Autowired
	private DiscoveryClient discoveryClient;
	private final RestTemplate template  = new RestTemplate();
	
	@GetMapping(value = "/{itemId}/check")
	public Map<?,?> verifyItem(@PathVariable String itemId)
	{
		List<ServiceInstance> instances = discoveryClient.getInstances("order-service");
		ServiceInstance instance = instances.get(0);
		String URL=instance.getUri()+"/api/stock/"+itemId;
		return template.getForObject(URL, Map.class);
		
		
		
	}
	

}
