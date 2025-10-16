# Bank Request Response Microservice

Microservicio implementando Clean Architecture para el manejo de solicitudes y respuestas bancarias.

## Antes de Iniciar

Este proyecto sigue los principios de Clean Architecture, separando las responsabilidades en capas bien definidas. Empezaremos por explicar los diferentes componentes del proyecto, partiendo de los componentes externos, continuando con los componentes core de negocio (dominio) y por último el inicio y configuración de la aplicación.

Lee el artículo [Clean Architecture — Aislando los detalles](https://medium.com/bancolombia-tech/clean-architecture-aislando-los-detalles-4f9530f35d7a)

# Arquitectura

![Clean Architecture](https://miro.medium.com/max/1400/1*ZdlHz8B0-qu9Y-QO3AXR_w.png)

## Estructura del Proyecto

```
bank_request_response_ms/
├── applications/
│   └── app-service/           # Aplicación principal (Spring Boot)
├── domain/
│   ├── model/                 # Entidades y modelos del dominio
│   └── usecase/               # Casos de uso del negocio
├── infrastructure/
│   ├── driven-adapters/
│   │   └── h2db/             # Adaptador de base de datos H2
│   ├── entry-points/
│   │   └── reactive-web/     # API REST reactiva
│   └── helpers/              # Utilidades compartidas
└── deployment/
    └── Dockerfile            # Configuración de contenedor
```

## Domain

### Model
Es el módulo más interno de la arquitectura, pertenece a la capa del dominio y encapsula la lógica y reglas del negocio mediante modelos y entidades del dominio.

### Usecase
Este módulo gradle perteneciente a la capa del dominio, implementa los casos de uso del sistema, define lógica de aplicación y reacciona a las invocaciones desde el módulo de entry points, orquestando los flujos hacia el módulo de entities.

## Infrastructure

### Helpers

En el apartado de helpers tendremos utilidades generales para los Driven Adapters y Entry Points.

Estas utilidades no están arraigadas a objetos concretos, se realiza el uso de generics para modelar comportamientos genéricos de los diferentes objetos de persistencia que puedan existir, este tipo de implementaciones se realizan basadas en el patrón de diseño [Unit of Work y Repository](https://medium.com/@krzychukosobudzki/repository-design-pattern-bc490b256006)

Estas clases no pueden existir solas y debe heredarse su comportamiento en los **Driven Adapters**

### Driven Adapters

Los driven adapters representan implementaciones externas a nuestro sistema, como lo son conexiones a servicios rest, soap, bases de datos, lectura de archivos planos, y en concreto cualquier origen y fuente de datos con la que debamos interactuar.

#### H2DB
Adaptador para la base de datos H2, proporcionando persistencia en memoria para desarrollo y testing.

### Entry Points

Los entry points representan los puntos de entrada de la aplicación o el inicio de los flujos de negocio.

#### Reactive Web
API REST reactiva construida con Spring WebFlux, proporcionando endpoints para el manejo de solicitudes y respuestas bancarias.

## Applications

### App Service
Este módulo es el más externo de la arquitectura, es el encargado de ensamblar los distintos módulos, resolver las dependencias y crear los beans de los casos de uso (UseCases) de forma automática, inyectando en éstos instancias concretas de las dependencias declaradas. Además inicia la aplicación (es el único módulo del proyecto donde encontraremos la función "public static void main(String[] args)").

**Los beans de los casos de uso se disponibilizan automáticamente gracias a un '@ComponentScan' ubicado en esta capa.**

## Tecnologías Utilizadas

- **Spring Boot 3.5.6**: Framework principal
- **Spring WebFlux**: Para programación reactiva
- **H2 Database**: Base de datos en memoria
- **Lombok**: Para reducir código boilerplate
- **Gradle**: Herramienta de construcción
- **Clean Architecture Plugin**: Para mantener la estructura arquitectónica

## Comandos Útiles

### Construcción del proyecto
```bash
./gradlew build
```

### Ejecutar la aplicación
```bash
./gradlew bootRun
```

### Ejecutar tests
```bash
./gradlew test
```

### Generar reporte de cobertura
```bash
./gradlew jacocoTestReport
```

## Configuración

El proyecto utiliza configuración por defecto de Spring Boot. La base de datos H2 se ejecuta en memoria y es accesible a través de la consola web en desarrollo.
