# Spring OpenAPI - Example REST API

A practical Spring Boot example that demonstrates how to build a REST API from an OpenAPI specification using the OpenAPI Maven Plugin and Spring Boot 3.4.4.

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-%23C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Swagger](https://img.shields.io/badge/-Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

Spring OpenAPI is a compact but complete sample application for exposing a delegated REST API where generated interfaces and DTOs are implemented by a custom controller and service layer.

## 📦 Why this Project Exists

- It provides a clear example of integrating Spring Boot with OpenAPI Generator.
- It demonstrates how to implement a delegated API where generated interfaces are backed by custom application logic.
- It offers a simple REST interface that can be run locally, explored easily and extended for more advanced use cases.

## 🎯 Key Features

- REST endpoints generated from an OpenAPI specification.
- Delegate-based controller implementation with Spring Boot 3.4.4.
- Swagger documentation through Springdoc OpenAPI.
- Example request and response DTOs generated from the spec.

## 📂 Project Structure

The project is organized into a small set of functional layers that make the flow easy to follow:

- Controllers for exposing the REST API.
- Services for handling the business logic.
- Generated OpenAPI classes for interfaces and DTOs.
- Exception handling and custom error responses.

## 🚀 Getting Started

### Prerequisites

- Java 21+.
- Maven 3.9.3+.
- A working internet connection to pull Maven dependencies.

### Configuration

Application settings such as the server port, context path and servlet path are defined in the application configuration file.

### Build the Application

```bash
mvn clean install
```

### Run the Application

You can run the application directly with Maven:

```bash
mvn spring-boot:run
```

Once the application is running, you can inspect the API at:

- http://localhost:8081/openapi/api/swagger-ui/index.html

## 📚 API Reference

The API is defined using OpenAPI 3.0.3 and exposes endpoints under the `/v1/example` path. Depending on the endpoint and the outcome, it returns either a success response (ResponseDto) or an error response (ErrorDto).

### Overview

- **Title:** OpenAPI Example
- **Description:** An example of OpenAPI Generator with Spring Boot 3.4.4
- **Version:** `1.0.0`
- **Base Path:** `/openapi/api`

> Note: The microservice is running under the context path /openapi and the servlet path /api, so the full endpoint base is /openapi/api.

### Servers

- **Default Server:**
    - URL: https://localhost:8081
    - Description: Default server

### Tags

- **Example:**
    - Description: Example tag for API endpoints

### Endpoints

#### `GET /openapi/api/v1/example`

- **Summary:** Example GET endpoint
- **Responses:**
    - `200 OK`: Returns a JSON object following the ResponseDto schema.
    - `404 Not Found`: Returns a JSON object following the ErrorDto schema.

#### `POST /openapi/api/v1/example`

- **Summary:** Example POST endpoint
- **Request Body:** JSON data following the Body schema, which requires id and name.
- **Responses:**
    - `200 OK`: Returns a JSON object following the ResponseDto schema.
    - `404 Not Found`: Returns a JSON object following the ErrorDto schema.

#### `GET /openapi/api/v1/example/{id}`

- **Summary:** Example GET endpoint for a given ID
- **Path Parameter:**
    - `id` (integer, int64) – The ID for the example.
- **Responses:**
    - `200 OK`: Returns a JSON object following the ResponseDto schema.
    - `404 Not Found`: Returns a JSON object following the ErrorDto schema.

#### `GET /openapi/api/v1/example/name`

- **Summary:** Example GET endpoint for a given name
- **Query Parameter:**
    - `name` (string, maxLength: 20) – The name for the example.
- **Responses:**
    - `200 OK`: Returns a JSON object following the ResponseDto schema.
    - `404 Not Found`: Returns a JSON object following the ErrorDto schema.

### Schemas

#### Body

```yaml
type: object
required:
    - id
    - name
properties:
    id:
        type: integer
        description: An example number
        example: 1
    name:
        type: string
        description: An example string
        example: Example
        maxLength: 20
```

#### ResponseDto

```yaml
type: object
required:
    - message
description: Example success response schema
properties:
    message:
        type: string
        description: The response message
        example: 'Hello world!'
```

#### ErrorDto

```yaml
type: object
required:
    - code
    - message
description: Example error response schema
properties:
    code:
        type: integer
        description: The error code
        example: 404
    message:
        type: string
        description: The error message
        example: The object was not found
```

## 🧩 Implementation Notes

- The ExampleApiController implements the generated API interface and delegates calls to the service layer.
- The ExampleService contains the business logic. For instance, the service randomly returns a successful response or throws a NotFoundException.
- The generated DTO classes such as Body, ResponseDto and ErrorDto define the request and response structures according to the OpenAPI specification.

## ℹ️ Additional Information

- OpenAPI Generator: The API interfaces and DTOs are generated by the OpenAPI Maven plugin.
- Spring Boot 3.4.4: This project uses Spring Boot 3.4.4, leveraging the latest features and improvements.

## 👨‍💻 Author

Ángel Gamaza - angel.gamaza@gmail.com
