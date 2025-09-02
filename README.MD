# Todo REST API

A comprehensive Spring Boot REST API for managing todos with complete CRUD operations, robust error handling, and clean layered architecture.

## ✨ Features

- ✅ Complete CRUD operations (Create, Read, Update, Delete)
- ✅ Input validation with detailed error messages
- ✅ Custom exception handling with proper HTTP status codes
- ✅ Clean layered architecture with separation of concerns
- ✅ Spring Data JPA integration
- ✅ Global exception handling
- ✅ Pre-loaded sample data
- ✅ RESTful API design
- ✅ Thread-safe operations

## 🚀 Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6+
- Database (H2 for development, MySQL/PostgreSQL for production)

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. The API will be available at `http://localhost:8080`

## 📁 Project Structure

```
com.example.todo
├── controller
│   └── TodoController.java           ← Handles REST endpoints
├── service
│   ├── TodoService.java              ← Service interface
│   └── TodoServiceImpl.java          ← Implements business logic with JPA
├── repository
│   └── TodoRepository.java           ← Spring Data JPA repository
├── model
│   └── Todo.java                     ← JPA entity with validation annotations
├── exception
│   ├── TodoNotFoundException.java    ← Custom exception for 404
│   └── GlobalExceptionHandler.java   ← Handles validation, 404, and other exceptions globally
├── config (optional for larger apps)
│   └── AppConfig.java                ← Any custom Spring configuration
└── TodoApplication.java             ← Main Spring Boot application
```

## 🏗️ Architecture Overview

This application follows a clean layered architecture pattern:

### **Controller Layer** (`controller/`)
- **Purpose**: Handles HTTP requests and responses
- **Responsibilities**: REST endpoint definitions, request/response mapping
- **Files**: `TodoController.java`

### **Service Layer** (`service/`)
- **Purpose**: Contains business logic and orchestrates operations
- **Responsibilities**: Business rules, transaction management, data validation
- **Files**: `TodoService.java` (Interface), `TodoServiceImpl.java` (Implementation)

### **Repository Layer** (`repository/`)
- **Purpose**: Data access and persistence operations
- **Responsibilities**: Database operations via Spring Data JPA
- **Files**: `TodoRepository.java`

### **Model Layer** (`model/`)
- **Purpose**: Data representation and entity mapping
- **Responsibilities**: JPA entity definitions, validation annotations
- **Files**: `Todo.java`

### **Exception Layer** (`exception/`)
- **Purpose**: Centralized error handling and custom exceptions
- **Files**: `TodoNotFoundException.java`, `GlobalExceptionHandler.java`

## 🔄 Application Flow

```
HTTP Request
     ↓
TodoController (REST Layer)
     ↓
TodoService (Business Logic)
     ↓
TodoRepository (Data Access)
     ↓
Database
     ↓
Response flows back up through layers
     ↓
Exception Handling (if needed)
     ↓
GlobalExceptionHandler → Error Response
     ↓
Success Response → Client
```

### Flow Description:

1. **HTTP Request** arrives at the application
2. **TodoController** receives and processes the request
3. **TodoService** handles business logic and validation
4. **TodoRepository** performs database operations using Spring Data JPA
5. **Database** stores/retrieves data
6. **Response** flows back through the layers
7. **GlobalExceptionHandler** catches any exceptions and formats error responses
8. **Final Response** (success or error) is returned to the client

## 📡 API Endpoints

### Get All Todos
```bash
curl http://localhost:8080/todos
```
**Response:**
```json
[
  {
    "id": 1,
    "title": "Learn Spring Boot",
    "completed": false
  },
  {
    "id": 2,
    "title": "Build a Todo app",
    "completed": true
  }
]
```

### Get Todo by ID
```bash
curl http://localhost:8080/todos/1
```
**Response:**
```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "completed": false
}
```

### Create a New Todo
```bash
curl -X POST http://localhost:8080/todos \
     -H "Content-Type: application/json" \
     -d '{"title":"Read Java Book","completed":false}'
```
**Response:**
```json
{
  "id": 3,
  "title": "Read Java Book",
  "completed": false
}
```

### Update a Todo
```bash
curl -X PUT http://localhost:8080/todos/1 \
     -H "Content-Type: application/json" \
     -d '{"title":"Learn Spring Boot deeply","completed":true}'
```
**Response:**
```json
{
  "id": 1,
  "title": "Learn Spring Boot deeply",
  "completed": true
}
```

### Delete a Todo
```bash
curl -X DELETE http://localhost:8080/todos/1
```
**Response:** `204 No Content`

## ⚠️ Error Handling

The API includes comprehensive error handling for various scenarios:

### Validation Errors (400 Bad Request)
When invalid data is provided:
```json
{
  "title": "Title is required",
  "timestamp": "2024-01-15T10:30:00Z",
  "status": 400,
  "path": "/todos"
}
```

### Todo Not Found (404 Not Found)
When requesting a non-existent todo:
```json
{
  "error": "Todo not found with id 999",
  "timestamp": "2024-01-15T10:30:00Z",
  "status": 404,
  "path": "/todos/999"
}
```

### Server Errors (500 Internal Server Error)
For unexpected errors:
```json
{
  "error": "Something went wrong: Internal server error",
  "timestamp": "2024-01-15T10:30:00Z",
  "status": 500,
  "path": "/todos"
}
```

## 📊 Data Model

### Todo Entity
```json
{
  "id": "Long (auto-generated)",
  "title": "String (required, not blank)",
  "completed": "boolean (default: false)"
}
```

## 🔧 Key Components

- **GlobalExceptionHandler**: Centralized error handling with proper HTTP status codes
- **TodoNotFoundException**: Custom exception for missing todos
- **TodoService & TodoServiceImpl**: Business logic with JPA integration
- **TodoRepository**: Spring Data JPA repository for database operations
- **Todo Entity**: JPA entity with validation annotations
- **TodoController**: REST endpoints with proper HTTP methods

## 📚 Sample Data

The application comes pre-loaded with sample todos:
1. "Learn Spring Boot" (not completed)
2. "Build a Todo app" (completed)

## 🛠️ Technology Stack

- **Spring Boot** - Application framework
- **Spring Data JPA** - Data persistence layer
- **Spring Web** - REST API support
- **Spring Validation** - Input validation
- **H2/MySQL/PostgreSQL** - Database options
- **Java 11+** - Programming language
- **Maven** - Build tool

## 🏆 Best Practices Implemented

- **Layered Architecture** for maintainability and scalability
- **Dependency Injection** for loose coupling
- **Exception Handling** for robust error management
- **Validation Annotations** for data integrity
- **RESTful Design** following HTTP standards
- **Clean Code** principles with proper separation of concerns

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Make your changes
4. Add tests if applicable
5. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
6. Push to the branch (`git push origin feature/AmazingFeature`)
7. Submit a pull request

## 📄 License

This project is open source and available under the MIT License.

---

*This structure promotes clean code principles, maintainability, and follows Spring Boot best practices with proper layered architecture.*
