# Bank Management System

## 1. Project Overview

Bank Management System is a Java Spring Boot REST API application for managing banking operations.

The application uses JWT-based authentication to secure API access and MySQL for persistent data storage.

## 2. Technology Stack

- Java
- Spring Boot
- Spring Security and JWT Authentication
- Spring Data JPA
- MySQL
- Maven

## 3. Project Structure

```text
bank/
├── database/
├── src/
│   ├── main/
│   │   ├── java/com/banking/bank/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── Utils/
│   │   │   └── BankApplication.java
│   │   └── resources/
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## 4. Authentication

The application uses JSON Web Tokens (JWT) for authentication.

Authentication flow:

1. The client submits login credentials.
2. The application validates the credentials.
3. A JWT token is generated after successful authentication.
4. The client uses the token when accessing protected endpoints.

## 5. Environment Configuration

The following environment variables are required:

| Variable | Description |
|---|---|
| DB_USERNAME | MySQL database username |
| DB_PASSWORD | MySQL database password |
| JWT_SECRET | Secret key used for JWT signing |

Configure these variables before starting the application.

Do not store actual credentials or JWT secrets in source code.

## 6. Database Setup

1. Install MySQL.
2. Create the database used by the application.
3. Import the database schema from the `database/` directory, if required.
4. Configure the database connection in `application.properties`.
5. Ensure the MySQL server is running.

## 7. Build and Run

Verify the project:

```bash
mvn clean verify
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

## 8. API Details

REST API endpoints are defined in the `BankController` class.

Refer to the controller and DTO classes for the supported operations, endpoint paths, HTTP methods and request formats.

## 9. Verification

The application can be verified using:

- Maven compilation and verification
- Postman for REST API requests
- JWT generation through the login flow
- MySQL database checks

## 10. Security

- JWT secrets are supplied through environment variables.
- Database credentials are externalized.
- Sensitive configuration values must not be committed.
- Authentication and authorization behavior should be verified before deployment.
