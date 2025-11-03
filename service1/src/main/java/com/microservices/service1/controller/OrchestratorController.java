package com.microservices.service1.controller;

import com.microservices.service1.dto.CharacterClassDTO;
import com.microservices.service1.dto.ConcatenatedResponse;
import com.microservices.service1.dto.NameRequest;
import com.microservices.service1.entity.CharacterClass;
import com.microservices.service1.service.CharacterClassService;
import com.microservices.service1.service.OrchestratorService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@Api(tags = "Service 1 - Orchestrator API")
public class OrchestratorController {

    private static final Logger logger = LoggerFactory.getLogger(OrchestratorController.class);

    private final OrchestratorService orchestratorService;
    private final CharacterClassService characterClassService;

    public OrchestratorController(OrchestratorService orchestratorService,
                                  CharacterClassService characterClassService) {
        this.orchestratorService = orchestratorService;
        this.characterClassService = characterClassService;
    }

    @GetMapping("/health")
    @ApiOperation(value = "Health check endpoint", response = String.class)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Service is up")
    })
    public ResponseEntity<String> healthCheck() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);
        
        try {
            logger.info("[TraceID: {}] Health check called", traceId);
            return ResponseEntity.ok("Up");
        } finally {
            MDC.remove("traceId");
        }
    }

    @PostMapping("/concatenate")
    @ApiOperation(value = "Concatenate responses from Service 2 and Service 3", 
                  response = ConcatenatedResponse.class)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Successfully concatenated responses"),
        @ApiResponse(code = 400, message = "Invalid JSON payload"),
        @ApiResponse(code = 500, message = "Internal server error")
    })
    public ResponseEntity<ConcatenatedResponse> concatenate(@Valid @RequestBody NameRequest nameRequest) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] POST /api/concatenate called with request: {}", traceId, nameRequest);
            String result = orchestratorService.orchestrate(nameRequest);
            return ResponseEntity.ok(new ConcatenatedResponse(result));
        } catch (Exception e) {
            logger.error("[TraceID: {}] Error in concatenate endpoint: {}", traceId, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ConcatenatedResponse("Error: " + e.getMessage()));
        } finally {
            MDC.remove("traceId");
        }
    }

    // ==================== TASK 2 Endpoints ====================

    // Note: Specific literal paths MUST come before parameterized paths to avoid routing conflicts

    @PostMapping("/characters/initialize")
    @ApiOperation(value = "Initialize database with sample data")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Database initialized successfully")
    })
    public ResponseEntity<String> initializeData() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] POST /api/characters/initialize called", traceId);
            characterClassService.initializeData();
            return ResponseEntity.ok("Database initialized with sample data");
        } finally {
            MDC.remove("traceId");
        }
    }

    @GetMapping("/characters/nested")
    @ApiOperation(value = "Get character classes in nested structure",
                  response = CharacterClassDTO.class, responseContainer = "List")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Successfully retrieved nested structure")
    })
    public ResponseEntity<List<CharacterClassDTO>> getNestedCharacterClasses() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] GET /api/characters/nested called", traceId);
            List<CharacterClassDTO> nestedStructure = characterClassService.buildNestedStructure();
            return ResponseEntity.ok(nestedStructure);
        } finally {
            MDC.remove("traceId");
        }
    }

    @GetMapping("/characters")
    @ApiOperation(value = "Get all character classes (flat list)", response = CharacterClass.class,
                  responseContainer = "List")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Successfully retrieved all character classes")
    })
    public ResponseEntity<List<CharacterClass>> getAllCharacterClasses() {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] GET /api/characters called", traceId);
            List<CharacterClass> classes = characterClassService.findAll();
            return ResponseEntity.ok(classes);
        } finally {
            MDC.remove("traceId");
        }
    }

    @PostMapping("/characters")
    @ApiOperation(value = "Add a new character class", response = CharacterClass.class)
    @ApiResponses(value = {
        @ApiResponse(code = 201, message = "Character class created successfully"),
        @ApiResponse(code = 400, message = "Invalid input")
    })
    public ResponseEntity<CharacterClass> addCharacterClass(@RequestBody CharacterClass characterClass) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] POST /api/characters called", traceId);
            CharacterClass saved = characterClassService.save(characterClass);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } finally {
            MDC.remove("traceId");
        }
    }

    @GetMapping("/characters/{id}")
    @ApiOperation(value = "Get character class by ID", response = CharacterClass.class)
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Successfully retrieved character class"),
        @ApiResponse(code = 404, message = "Character class not found")
    })
    public ResponseEntity<CharacterClass> getCharacterClassById(@PathVariable Long id) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("[TraceID: {}] GET /api/characters/{} called", traceId, id);
            return characterClassService.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } finally {
            MDC.remove("traceId");
        }
    }
}
