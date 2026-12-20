package com.ajay.Controller;

import java.util.Map;

import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock")
@EnableDiscoveryClient
public class StockController {
	@GetMapping("/{itemId}")
    public Map<String, Object> checkStock(@PathVariable String itemId) {
        return Map.of("itemId", itemId, "available", true, "port", 9991);
    }
}
