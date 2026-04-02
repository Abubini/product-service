# Product Service — Spring Boot REST API

![CI](https://github.com/abubini/product-service/actions/workflows/ci.yml/badge.svg)

## Overview

This project is a simple enterprise-style RESTful microservice built using **Spring Boot 3** and **Java 17**.
The service provides a basic **Product API** that allows clients to create products and retrieve product data through HTTP endpoints.

The application demonstrates a standard **layered enterprise architecture** consisting of:

* Controller Layer (HTTP request handling)
* Service Layer (business logic)
* Repository Layer (database access)
* Entity Layer (database model)

An **H2 in-memory database** is used so the application can run without installing an external database.

The project also includes:

* Unit testing using **JUnit 5** and **Mockito**
* Automated builds using **GitHub Actions CI**
* A health check endpoint for service monitoring

---

# Technology Stack

* Java 21
* Spring Boot 3.x
* Spring Web
* Spring Data JPA
* H2 Database
* Maven
* JUnit 5
* Mockito
* GitHub Actions (CI)

---

# Project Structure

```
src/main/java/com/ctbe/productservice

├── controller
│   ├── ProductController.java
│   └── HealthController.java
│
├── service
│   └── ProductService.java
│
├── repository
│   └── ProductRepository.java
│
├── model
│   └── Product.java
│
└── ProductServiceApplication.java

src/main/resources
└── application.properties

src/test/java
└── ProductServiceTest.java
```

Each layer has a specific responsibility:

| Layer      | Responsibility                      |
| ---------- | ----------------------------------- |
| Controller | Handles HTTP requests and responses |
| Service    | Implements business logic           |
| Repository | Performs database operations        |
| Entity     | Represents database tables          |

---

# Getting Started

## Prerequisites

Make sure the following tools are installed:

* Java 17+
* Maven 3.8+
* Git
* Docker (used in later labs)

Verify installation:

```bash
java --version
mvn --version
git --version
docker --version
```

---

# Running the Application

Clone the repository:

```bash
git clone https://github.com/<your-username>/product-service.git
cd product-service
```

Run the application:

```bash
mvn spring-boot:run
```

The server will start on:

```
http://localhost:8080
```

---

# Database

This project uses an **H2 in-memory database**.

Database configuration is located in:

```
src/main/resources/application.properties
```

You can access the H2 console at:

```
http://localhost:8080/h2-console
```

Default connection settings:

```
JDBC URL: jdbc:h2:mem:productdb
Username: sa
Password: (empty)
```

---

# API Endpoints

| Method | Endpoint       | Description              |
| ------ | -------------- | ------------------------ |
| GET    | /products      | Retrieve all products    |
| GET    | /products/{id} | Retrieve a product by ID |
| POST   | /products      | Create a new product     |
| GET    | /health        | Service health check     |

---

# Example API Usage

## Get All Products

```
GET /products
```

Response:

```json
[
  {
    "id": 1,
    "name": "Laptop",
    "price": 1200.0
  },
  {
    "id": 2,
    "name": "Monitor",
    "price": 350.0
  }
]
```

---

## Create Product

```
POST /products
Content-Type: application/json
```

Request Body:

```json
{
  "name": "Webcam",
  "price": 99.99
}
```

Response:

```
201 Created
```

```json
{
  "id": 4,
  "name": "Webcam",
  "price": 99.99
}
```

---

# Running Tests

Run unit tests using Maven:

```bash
mvn test
```

All tests should pass successfully.

The tests verify the service layer using **Mockito mocks** to simulate database behavior.

---

# Continuous Integration

This project uses **GitHub Actions** for Continuous Integration.

The CI pipeline:

1. Checks out the repository
2. Installs Java 17
3. Builds the project
4. Runs all unit tests

Workflow file:

```
.github/workflows/ci.yml
```

Every push to the `main` branch automatically triggers the pipeline.

---

# Reflection Questions

## 1. What is the purpose of the Service layer?

The service layer contains the business logic of the application.
It acts as an intermediary between controllers and repositories.

Controllers should never access repositories directly because this would mix HTTP handling with business logic.
Using a service layer improves maintainability, testability, and separation of concerns.

---

## 2. Why do enterprise systems use layered architecture?

Layered architecture separates responsibilities into different components.
This makes the system easier to maintain, test, and scale.

Benefits include:

* Cleaner code organization
* Easier testing
* Reduced coupling between components
* Easier replacement of individual layers

Without layers, all logic would be mixed in a single class, making the system difficult to manage.

---

## 3. Advantages of Spring Data JPA over JDBC

Spring Data JPA simplifies database access by eliminating much of the boilerplate code required in JDBC.

Advantages include:

1. Automatic CRUD method generation (save, findAll, delete, etc.)
2. Automatic query generation based on method names
3. Object-relational mapping between Java objects and database tables
4. Integration with Spring dependency injection and transaction management

---

## 4. Why use mocks in unit tests?

Mocks allow us to isolate the class being tested from its dependencies.

Using a mock repository ensures that:

* Tests run faster
* Tests do not depend on a real database
* Test results are deterministic

This ensures the unit test focuses only on the logic inside the service layer.

---

## 5. Difference between `create-drop` and `update`

`create-drop` recreates the database schema every time the application starts and deletes it when the application stops.
It is useful during development and testing.

`update` updates the existing database schema without deleting data.
It is useful when working with persistent databases during development.

In production environments, schema migrations are usually handled using tools like **Flyway** or **Liquibase** instead of automatic schema updates.

---

# Author

Software Engineering Lab
Enterprise Application Development
Addis Ababa University
