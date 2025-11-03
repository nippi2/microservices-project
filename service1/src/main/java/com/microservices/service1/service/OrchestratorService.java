package com.microservices.service1.service;

import com.microservices.service1.annotation.LogMethodParam;
import com.microservices.service1.dto.NameRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Service
public class OrchestratorService {

    private static final Logger logger = LoggerFactory.getLogger(OrchestratorService.class);

    private final RestTemplate restTemplate;

    @Value("${service2.url}")
    private String service2Url;

    @Value("${service3.url}")
    private String service3Url;

    public OrchestratorService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @LogMethodParam
    public String orchestrate(NameRequest nameRequest) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] Starting orchestration for request: {}", traceId, nameRequest);

            // Call Service 2 GET method
            logger.info("[TraceID: {}] Calling Service 2 GET method", traceId);
            String service2Response = callService2();
            logger.info("[TraceID: {}] Service 2 response: {}", traceId, service2Response);

            // Call Service 3 POST method
            logger.info("[TraceID: {}] Calling Service 3 POST method", traceId);
            String service3Response = callService3(nameRequest);
            logger.info("[TraceID: {}] Service 3 response: {}", traceId, service3Response);

            // Concatenate responses
            String concatenatedResponse = service2Response + " " + service3Response;
            logger.info("[TraceID: {}] Final concatenated response: {}", traceId, concatenatedResponse);

            return concatenatedResponse;
        } finally {
            MDC.remove("traceId");
        }
    }

    private String callService2() {
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(
                    service2Url + "/api/greeting",
                    String.class
            );
            return response.getBody();
        } catch (Exception e) {
            logger.error("Error calling Service 2: {}", e.getMessage());
            throw new RuntimeException("Failed to call Service 2", e);
        }
    }

    private String callService3(NameRequest nameRequest) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<NameRequest> request = new HttpEntity<>(nameRequest, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(
                    service3Url + "/api/process",
                    request,
                    String.class
            );
            return response.getBody();
        } catch (Exception e) {
            logger.error("Error calling Service 3: {}", e.getMessage());
            throw new RuntimeException("Failed to call Service 3", e);
        }
    }
}
