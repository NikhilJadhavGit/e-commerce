# E-commerce Microservices Platform

This repository contains a **full-stack e-commerce application** built using
**Spring Boot microservices** for the backend and a **frontend application** that
will be added in the near future.

The project demonstrates real-world backend architecture, clean separation of
concerns, and scalable microservices patterns.

## Domain Overview
- Product catalog (implemented)
- Orders (planned)
- Inventory (planned)
- Users & authentication (planned)
- Payments (planned)

## Architecture
Backend:
- Spring Boot
- Spring Cloud Config Server
- Eureka Server
- RabbitMQ + Spring Cloud Bus
- PostgreSQL
- Spring Data JPA
- Optimistic locking
- MapStruct

Frontend (Planned):
- React
- TypeScript
- REST API integration

## Repository Structure
ecommerce-microservices/
backend/
frontend/
docs/

## Services
config-server (8888)
eureka-server (8761)
product-ms (8081)

Author: Nikhil Jadhav
