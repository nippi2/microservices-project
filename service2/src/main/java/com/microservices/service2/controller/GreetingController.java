package com.microservices.service2.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class GreetingController {

    private static final Logger logger = LoggerFactory.getLogger(GreetingController.class);

    @GetMapping("/greeting")
    public ResponseEntity<String> getGreeting() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] GET /api/greeting called", traceId);
            String greeting = "Hello";
            logger.info("[TraceID: {}] Returning greeting: {}", traceId, greeting);
            return ResponseEntity.ok(greeting);
        } finally {
            MDC.remove("traceId");
        }
    }
}
