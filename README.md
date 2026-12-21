# Platform Demo

A Spring Boot application for managing notes through a REST API.

---

## Requirements

- Java 21
- Maven 3.9
- Docker

---

## Getting Started

### Run the Application

    ./mvnw spring-boot:run

The application will start at:

http://localhost:8080

### Run Tests

    ./mvnw test

---

## REST API Documentation

**Base URL:** `http://localhost:8080/api/notes`

### Available Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/notes/` | Create a new note |
| GET | `/api/notes/` | Retrieve all notes |
| GET | `/api/notes/{id}` | Retrieve a specific note |
| DELETE | `/api/notes/{id}` | Delete a note |

---

### 1. Create a Note

**POST** `/api/notes/`

Creates a new note.

Example:

    curl -X POST http://localhost:8080/api/notes/ \
    -H "Content-Type: application/json" \
    -d '{"title":"My First Note","content":"Learning Spring Boot"}'

### 2. Retrieve All Notes

**GET** `/api/notes/`

Returns all available notes.

Example:

    curl http://localhost:8080/api/notes/

### 3. Retrieve a Specific Note

**GET** `/api/notes/{id}`

Returns a note based on its ID.

Example:

    curl http://localhost:8080/api/notes/1

### 4. Delete a Note

**DELETE** `/api/notes/{id}`

Deletes a note based on its ID.

Example:

    curl -X DELETE http://localhost:8080/api/notes/1

---

## Project Commands

| Command | Description |
|---------|-------------|
| `./mvnw spring-boot:run` | Start the application |
| `./mvnw test` | Run tests |
| `./mvnw clean` | Clean the build directory |
| `./mvnw package` | Build the application JAR |

---

## Technologies

- Java 21
- Spring Boot
- Maven
- Docker
- REST API

---

## License

This project is intended for demonstration and learning purposes.
