# Microservices Project - Spring Boot 2.7

A comprehensive three-service microservice architecture demonstrating service orchestration, REST API invocation, error handling, distributed tracing, and database operations.

## Project Overview

This project consists of three Spring Boot microservices:

- **Service 1 (Orchestrator)** - Port 8080: Main orchestrator service that coordinates calls to Service 2 and Service 3, includes database operations and nested structure building
- **Service 2 (Greeting)** - Port 8081: Returns greeting message
- **Service 3 (Processor)** - Port 8082: Processes name data and returns concatenated results

## Architecture

```
┌─────────────────┐
│   Service 1     │ (Port 8080)
│  (Orchestrator) │
│   + Database    │
└────────┬────────┘
         │
         ├──GET──► Service 2 (Port 8081)
         │         Returns: "Hello"
         │
         └──POST─► Service 3 (Port 8082)
                   Returns: "John Doe"
```

## Features Implemented

### Task 1: Microservice Orchestration
✅ Three Spring Boot 2.7 microservices  
✅ RESTful API endpoints with Swagger UI  
✅ Service-to-service communication  
✅ Distributed tracing with TraceID  
✅ Comprehensive error handling  
✅ JSON validation  
✅ Health check endpoints  

### Task 2: Database Operations
✅ H2 in-memory database (PostgreSQL ready)  
✅ Hibernate entity with auto-creation  
✅ CRUD operations  
✅ Efficient O(n) algorithm for nested structure  
✅ Custom @LogMethodParam annotation  
✅ AOP-based parameter logging  

## Technology Stack

- **Java**: 11
- **Spring Boot**: 2.7.14
- **Database**: H2 (in-memory) / PostgreSQL support
- **ORM**: Hibernate/JPA
- **API Documentation**: Swagger UI 3.0.0
- **Build Tool**: Maven
- **Logging**: SLF4J with MDC for tracing
