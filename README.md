# Spring Boot JWT Authentication

A RESTful authentication system built with **Java and Spring Boot**, implementing user registration and login using **Spring Security, JWT, and BCrypt password hashing**.

## Features

- User Registration (Sign Up)
- User Login
- Password hashing using BCrypt
- JWT generation and validation
- JWT-based authentication
- Custom UserDetailsService
- Spring Security configuration
- MySQL database integration

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- JSON Web Token (JWT)
- BCrypt
- MySQL
- Maven

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── ...
│   └── resources/
│       └── application.properties
└── test/
    └── java/
```

## Getting Started

### Prerequisites

Make sure you have installed:

- Java
- Maven (or use the included Maven Wrapper)
- MySQL

### Configuration

Configure your database connection and JWT secret using environment variables.

Example:

```properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/database1}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}
jwt.secret=${JWT_SECRET}
```

Make sure to provide your own database credentials and a secure JWT secret.

### Run the Application

Clone the repository:

```bash
git clone https://github.com/moaz20044/spring-jwt-authentication.git
```

Navigate to the project directory:

```bash
cd spring-jwt-authentication
```

Run using Maven Wrapper:

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

## Authentication Endpoints

The project provides endpoints for user registration and login.

Check the `UserController` class for the exact endpoint paths and request formats.

## Security

- Passwords are hashed before being stored.
- JWT is used for authentication.
- Sensitive configuration values should be stored in environment variables and never committed to version control.

## Author

**Moaz**


---

*This project was built as part of my journey in Java Backend Development and learning Spring Boot and Spring Security.*
