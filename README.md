# Task Manager API

A RESTful Task Management API built with Spring Boot and PostgreSQL, featuring JWT authentication, DTO pattern, pagination, soft delete, and Swagger documentation.

## Tech Stack
- Java, Spring Boot
- PostgreSQL, JPA/Hibernate
- JWT (Spring Security)
- Swagger/OpenAPI
- Postman

## Features
- Full CRUD operations on tasks
- Soft delete with timestamp-based audit logging
- JWT authentication for secure endpoint access
- DTO pattern with separate request/response models and manual mappers
- Pagination and filtering on task endpoints
- REST API documentation via Swagger UI

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/auth/register` | Register user |
| POST | `/api/v1/auth/login` | Login and get JWT |
| GET | `/api/v1/tasks` | Get all tasks (paginated) |
| POST | `/api/v1/tasks` | Create a task |
| PUT | `/api/v1/tasks/{id}` | Update a task |
| DELETE | `/api/v1/tasks/{id}` | Soft delete a task |

## Getting Started

```bash
# Clone the repo
git clone https://github.com/AnmolSingh28/TaskManagerAPI.git

# Configure PostgreSQL in application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/taskdb
spring.datasource.username=your_username
spring.datasource.password=your_password

# Run the project
./mvnw spring-boot:run
```

## Swagger UI
Access API docs at: `http://localhost:8080/swagger-ui/index.html`

## Learning Outcomes
- DTO pattern and layered architecture (Controller → Service → Repository)
- JWT authentication with Spring Security
- JPA/Hibernate with PostgreSQL
- REST API best practices
