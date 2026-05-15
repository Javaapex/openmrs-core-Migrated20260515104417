# 8546086d-5278-4466-9333-6fa5db3d9f0d — Microservices

This project was automatically decomposed from a monolithic application into independent microservices.

## Architecture

| Service | Port | Database | Description |
|---------|------|----------|-------------|
| api-gateway | 8080 | — | Spring Cloud Gateway with Eureka discovery |
| api-service | 8081 | PostgreSQL | 67 service classes, 56 repository classes |

## Quick Start

```bash
# Start all services with Docker Compose
docker-compose up --build

# Or build individually
cd <service-name>
mvn clean package -DskipTests
java -jar target/<service-name>-1.0.0-SNAPSHOT.jar
```

## Service Discovery

Eureka dashboard: http://localhost:8761

## API Gateway

All services are accessible through the API Gateway at http://localhost:8080
