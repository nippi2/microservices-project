package com.microservices.service3.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microservices.service3.dto.NameRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProcessorController {

    private static final Logger logger = LoggerFactory.getLogger(ProcessorController.class);
    private final ObjectMapper objectMapper;

    public ProcessorController(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @PostMapping("/process")
    public ResponseEntity<String> processName(@Valid @RequestBody NameRequest nameRequest) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] POST /api/process called", traceId);
            
            // Log the received JSON
            String jsonString = objectMapper.writeValueAsString(nameRequest);
            logger.info("[TraceID: {}] Received JSON: {}", traceId, jsonString);
            
            // Concatenate name and surname
            String concatenatedName = nameRequest.getName() + " " + nameRequest.getSurname();
            logger.info("[TraceID: {}] Concatenated name: {}", traceId, concatenatedName);
            
            return ResponseEntity.ok(concatenatedName);
        } catch (Exception e) {
            logger.error("[TraceID: {}] Error processing request: {}", traceId, e.getMessage(), e);
            return ResponseEntity.badRequest().body("Error processing request");
        } finally {
            MDC.remove("traceId");
        }
    }
}
