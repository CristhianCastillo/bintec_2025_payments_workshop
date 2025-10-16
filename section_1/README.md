# Bintec 2025 Payments Workshop - Section 1

This workshop demonstrates a bank payment microservice implementation using Clean Architecture principles with Spring Boot and reactive programming.

## Project Overview

The `bank_request_response_ms` is a reactive microservice that handles payment transactions with asynchronous processing capabilities. It simulates real-world banking operations with configurable timing for different payment phases.

## Prerequisites

- Java 17 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)
- Git

## Quick Start

### 1. Import Project to IDE

```bash
# Clone or navigate to the project directory
cd bank_request_response_ms

# Import the project in your IDE as a Gradle project
```

### 2. Run the Application

**Option A: Using IDE**
- Open the project in your IDE
- Run the main application class
- The service will start on port 8082

**Option B: Using Gradle**
```bash
./gradlew bootRun
```

**Option C: Using JAR**
```bash
./gradlew build
java -jar build/libs/bank_request_response_ms.jar
```

### 3. Verify Application is Running

Check the application health:
```bash
curl http://localhost:8082/actuator/health
```

## API Endpoints

### Initialize Payment Transaction

Starts a new payment transaction with configurable timing for each phase.

```bash
curl --location 'http://localhost:8082/api/v1/init-payment' \
--header 'Content-Type: application/json' \
--data-raw '{
    "phoneNumberOrigin": "3193191948",
    "keyValueDestination": "@angularApp",
    "value": "30.000",
    "finalResultSpected": "OK",
    "initPaymentTime": 400,
    "debitPaymentTime": 5000,
    "creditPaymentTime": 500,
    "paymentResultTime": 300
}'
```

**Request Parameters:**
- `phoneNumberOrigin`: Origin phone number
- `keyValueDestination`: Destination identifier
- `value`: Payment amount
- `finalResultSpected`: Expected final result ("OK" or "ERROR")
- `initPaymentTime`: Initialization delay (ms)
- `debitPaymentTime`: Debit processing delay (ms)
- `creditPaymentTime`: Credit processing delay (ms)
- `paymentResultTime`: Final result delay (ms)

### Get Payment Status

Retrieves the current status of a payment transaction.

```bash
curl --location 'http://localhost:8082/api/v1/payment-status/{id}'
```

Example:
```bash
curl --location 'http://localhost:8082/api/v1/payment-status/1'
```

## Application Configuration

The service runs with the following default configuration:

- **Port**: 8082
- **Database**: H2 in-memory database
- **Console**: H2 console enabled for development
- **CORS**: Configured for localhost:4200 and localhost:8080

## Development Tools

### H2 Database Console

Access the H2 console at: http://localhost:8082/h2-console

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:bankdb`
- Username: `sa`
- Password: `sa`

### Actuator Endpoints

Monitor the application using Spring Boot Actuator:
- Health: http://localhost:8082/actuator/health
- Info: http://localhost:8082/actuator/info
- All endpoints: http://localhost:8082/actuator

## Architecture

This project follows Clean Architecture principles with:

- **Domain Layer**: Business logic and entities
- **Use Cases**: Application business rules
- **Infrastructure**: External concerns (database, web)
- **Entry Points**: REST API controllers

## Technology Stack

- Spring Boot 3.5.6
- Spring WebFlux (Reactive)
- H2 Database
- Lombok
- Gradle
- Clean Architecture Plugin

## Workshop Learning Objectives

1. Understanding reactive programming with Spring WebFlux
2. Implementing Clean Architecture in microservices
3. Handling asynchronous payment processing
4. Working with H2 in-memory database
5. API testing and monitoring

## Next Steps

After completing this section, you'll be ready to:
- Explore the reactive payment processing flow
- Understand the Clean Architecture implementation
- Test different payment scenarios
- Monitor application behavior through actuator endpoints
