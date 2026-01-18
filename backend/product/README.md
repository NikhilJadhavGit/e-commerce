
# ProductMS

ProductMS is a Spring Boot–based microservice responsible for storing and serving product data.
It is designed to showcase **production-ready microservice architecture** using Spring Cloud.

## 🚀 Tech Stack
- Java 21
- Spring Boot
- Spring Cloud Config Server
- Spring Cloud Bus (RabbitMQ)
- Eureka Service Discovery
- PostgreSQL
- Docker & Docker Compose

## 📦 Features
- RESTful CRUD APIs for products
- Pagination, sorting, and filtering
- Bean validation and global error handling
- Optimistic locking for concurrent updates
- Soft delete support
- Config-driven feature toggles with live refresh
- Event publishing using RabbitMQ
- Actuator endpoints for observability

## 🔧 Configuration
- Centralized configuration via Spring Cloud Config Server
- Dynamic refresh using `/actuator/busrefresh`
- Secrets managed via environment variables (`.env`)

## 📡 API Overview
Base URL:
```
/api/v1/products
```

Supported operations:
- Create Product
- Get Product by ID
- List Products (pagination & filters)
- Update Product
- Soft Delete Product

## 🔄 Dynamic Refresh
1. Update config in Git repository
2. Commit & push changes
3. Call:
```
POST /actuator/busrefresh
```
4. All services refresh configuration instantly

## 🐳 Local Development
Infrastructure services (PostgreSQL, RabbitMQ, pgAdmin) are managed using Docker Compose.

Start infra:
```
docker-compose up -d
```

## 🧪 Health Check
```
GET /actuator/health
```

## 📌 Purpose
This project is built to demonstrate:
- Real-world Spring Cloud usage
- Distributed system patterns
- Clean API design
- Production readiness

---
**Author:** Nikhil Jadhav
