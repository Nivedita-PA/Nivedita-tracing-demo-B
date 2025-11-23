package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@SpringBootApplication
@RestController
public class DemoBApplication {

    private static final Logger log = LoggerFactory.getLogger(DemoBApplication.class);
	public static void main(String[] args) {
		SpringApplication.run(DemoBApplication.class, args);
	}

    @GetMapping("/process")
    public Map<String, Object> process() {
        log.info("Service B received request and is calling Service C");
        RestTemplate rest = new RestTemplate();
        Map response = rest.getForObject("http://localhost:8082/db", Map.class);
        return Map.of("result", response);
    }
}
