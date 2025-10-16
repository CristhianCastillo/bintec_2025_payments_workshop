# Bank Reactive Microservice - Payment WebSocket Workshop

This workshop demonstrates a reactive microservice for bank payment management using WebSocket connections, implementing Clean Architecture principles.

## Project Overview

**Bank Reactive Server Microservice** handles real-time WebSocket connections for banking payment processing. It enables bidirectional communication between clients for payment initialization, result notifications, and user chat functionality.

### Technical Specifications
- **Framework**: Spring Boot 3.5.6
- **Architecture**: Clean Architecture
- **Protocol**: WebSocket (WS/WSS)
- **Port**: 8070
- **Version**: 1.0.0
- **Build Tool**: Gradle 8.14.3

## Prerequisites

- Java 17+
- IDE (IntelliJ IDEA, Eclipse, VS Code)
- wscat (for WebSocket testing)
- Postman (optional)

## Getting Started

### 1. Import Project to IDE
1. Open your IDE
2. Import the `bank_reactive_ms` project
3. Wait for Gradle dependencies to download

### 2. Run the Application

#### Using IDE:
- Run `MainApplication.java` located in `applications/app-service/src/main/java/co/com/bank/reactive/`

#### Using Gradle:
```bash
cd bank_reactive_ms
./gradlew bootRun
```

#### Using JAR:
```bash
./gradlew build
java -jar applications/app-service/build/libs/app-service.jar
```

### 3. Verify Application
- Application starts on port **8070**
- Check logs for successful startup
- Access H2 Console: http://localhost:8070/h2

## WebSocket Testing

Install wscat for WebSocket testing:
```bash
npm install -g wscat
```

Reference: [AWS WebSocket API Testing Guide](https://docs.aws.amazon.com/es_es/apigateway/latest/developerguide/apigateway-how-to-call-websocket-api-wscat.html)

## WebSocket Endpoints

### 1. Chat Endpoint
**Path**: `/chat`

Connect to chat:
```bash
wscat -c ws://localhost:8070/chat -H connectionId:headerValue1 --no-check
wscat -c ws://localhost:8070/chat --no-check
```

Send messages:
```json
{"targetConnectionId": "6d50a53c", "message": "Hello!"}
{"targetConnectionId": "b0724bc", "message": "Hey! What's up?"}
```

### 2. Payment Initialization
**Path**: `/payment-init`

Connect:
```bash
wscat -c ws://localhost:8070/payment-init --no-check
```

Initialize payment:
```json
{
  "phoneNumberOrigin": "3193191948",
  "keyValueDestination": "@criscast",
  "value": "$50.000",
  "finalResultSpected": "OK",
  "initPaymentTime": 1000,
  "debitPaymentTime": 500,
  "creditPaymentTime": 500,
  "paymentResultTime": 200
}
```

### 3. Payment Results
**Path**: `/payment-result`

Connect:
```bash
wscat -c ws://localhost:8070/payment-result --no-check
```

### 4. Secure Connection (WSS)
```bash
wscat -c wss://localhost:8070/chat -H connectionId:headerValue1 --no-check
```

## Project Architecture

This project follows **Clean Architecture** principles with the following modules:

### Domain Layer
- **model**: Domain entities and business models
- **usecase**: Business logic and use cases

### Infrastructure Layer
- **websocketserver**: WebSocket entry points
- **websocketclient**: WebSocket client adapter  
- **corebanking**: Banking system integration adapter

### Application Layer
- **app-service**: Main application configuration and startup

## Configuration

Key configuration in `application.yaml`:
```yaml
server:
  port: 8070

entry-point:
  websocketserver:
    chat-path: "/chat"
    payment-init-path: "/payment-init"
    payment-result-path: "/payment-result"

infrastructure:
  adapters:
    websocketclient:
      url: "ws://localhost:"
      port: "8070"
      payment-result-path: "/payment-result"
```

## Testing Scenarios

1. **Multi-client Chat**: Open multiple wscat connections to test real-time messaging
2. **Payment Flow**: Test complete payment initialization and result notification
3. **Connection Management**: Test connection/disconnection handling
4. **Error Handling**: Send malformed JSON to test error responses

## Troubleshooting

- **Port 8070 in use**: Change port in `application.yaml`
- **WebSocket connection fails**: Verify application is running and accessible
- **Dependencies issues**: Run `./gradlew clean build`

## Next Steps

- Explore the Clean Architecture implementation
- Review WebSocket handlers in the entry-points module
- Understand the reactive payment processing flow
- Test different payment scenarios and error conditions
