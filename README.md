# Bintec 2025 Payments Workshop

A comprehensive payment processing workshop demonstrating modern microservices architecture with reactive programming, WebSocket communication, and Angular frontend integration.

## Workshop Overview

This workshop consists of 4 progressive sections that build a complete payment processing system:

1. **Section 1**: Request-Response Microservice (Traditional REST API)
2. **Section 2**: Payment Web Application (Angular Frontend)
3. **Section 3**: Reactive Microservice (WebSocket Communication)
4. **Section 4**: Cloud Deployment (AWS Integration)

## Architecture

The workshop demonstrates Clean Architecture principles across all components, separating concerns into well-defined layers and promoting maintainable, testable code.

![Clean Architecture](https://miro.medium.com/max/1400/1*ZdlHz8B0-qu9Y-QO3AXR_w.png)

## Section 1: Bank Request Response Microservice

Traditional REST API microservice implementing Clean Architecture for banking request/response handling.

### Features
- Spring Boot 3.5.6 with WebFlux
- H2 in-memory database
- Clean Architecture structure
- Payment initialization and status tracking

### Quick Start
```bash
cd section_1/bank_request_response_ms
./gradlew bootRun
```

### API Examples
```bash
# Initialize payment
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

# Check payment status
curl --location 'http://localhost:8082/api/v1/payment-status/1'
```

## Section 2: Payment Web Application

Modern Angular 20 application with Bootstrap integration for payment processing interface.

### Features
- Angular 20.3.0 with TypeScript
- Bootstrap 5.3.8 responsive design
- WebSocket integration for real-time updates
- Comprehensive payment workflow

### Quick Start
```bash
cd section_2/payment_web_app
npm install
ng serve
```

### Prerequisites
- Node.js 18+
- Angular CLI 20.3.5

## Section 3: Bank Reactive Microservice

Reactive microservice using WebSocket for real-time payment processing and chat functionality.

### Features
- Spring Boot 3.5.6 reactive stack
- WebSocket server implementation
- Real-time payment processing
- Chat functionality between clients
- Clean Architecture with reactive patterns

### Quick Start
```bash
cd section_3/bank_reactive_ms
./gradlew bootRun
```

### WebSocket Examples

#### Chat Connection
```bash
wscat -c ws://localhost:8070/chat --no-check
```

Example messages:
```json
{"targetConnectionId": "6d50a53c", "message": "Hello!"}
{"targetConnectionId": "b0724bc", "message": "Hey! Whatsapp?"}
```

#### Payment Initialization
```bash
wscat -c ws://localhost:8070/payment-init --no-check
```

Example payload:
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

## Section 4: Cloud Deployment

AWS cloud deployment configuration and setup.

### Status
🚧 **In Development** - Cloud deployment configurations and documentation coming soon.

## Technology Stack

### Backend
- **Spring Boot 3.5.6**: Main framework
- **Spring WebFlux**: Reactive programming
- **WebSocket**: Real-time communication
- **H2 Database**: In-memory database
- **Gradle**: Build tool
- **Lombok**: Code generation

### Frontend
- **Angular 20.3.0**: Frontend framework
- **TypeScript 5.9.2**: Type-safe JavaScript
- **Bootstrap 5.3.8**: CSS framework
- **ng-bootstrap 19.0.1**: Angular Bootstrap components
- **RxJS 7.8.0**: Reactive programming

### Development Tools
- **Clean Architecture Plugin**: Architecture enforcement
- **Prettier**: Code formatting
- **Karma & Jasmine**: Testing framework

## Getting Started

### Prerequisites
- Java 17+
- Node.js 18+
- Angular CLI 20.3.5
- Gradle 8+

### Workshop Progression

1. **Start with Section 1**: Learn traditional REST API patterns
2. **Move to Section 2**: Build the frontend interface
3. **Progress to Section 3**: Implement reactive patterns with WebSocket
4. **Complete with Section 4**: Deploy to AWS cloud

### Running All Services

```bash
# Terminal 1 - Request/Response Service
cd section_1/bank_request_response_ms
./gradlew bootRun

# Terminal 2 - Reactive Service
cd section_3/bank_reactive_ms
./gradlew bootRun

# Terminal 3 - Angular App
cd section_2/payment_web_app
npm install
ng serve
```

## Learning Objectives

- Understand Clean Architecture principles
- Implement traditional REST APIs
- Build reactive microservices with WebSocket
- Create modern Angular applications
- Integrate frontend and backend services
- Deploy applications to AWS cloud

## Resources

- [Clean Architecture — Aislando los detalles](https://medium.com/bancolombia-tech/clean-architecture-aislando-los-detalles-4f9530f35d7a)
- [Repository Design Pattern](https://medium.com/@krzychukosobudzki/repository-design-pattern-bc490b256006)
- [AWS WebSocket API Documentation](https://docs.aws.amazon.com/es_es/apigateway/latest/developerguide/apigateway-how-to-call-websocket-api-wscat.html)

## Contributing

This is a workshop project. Each section builds upon the previous one, demonstrating progressive complexity and different architectural patterns.

## License

Educational workshop material for Bintec 2025.
