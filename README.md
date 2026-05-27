# Link Shortener API

A modern URL shortening API built with Java 21, Spring Boot, and PostgreSQL.

This project was developed following professional backend architecture practices, including layered structure, RESTful API design, database persistence with JPA/Hibernate, and Base62 encoding for unique short URL generation.

---

## Technologies

### Backend
- Java 21
- Spring Boot 3.x
- Spring Data JPA
- Hibernate
- Maven
- Lombok
- Spring Boot DevTools

### Database
- PostgreSQL
- PostgreSQL Driver

### Tools
- pgAdmin 4
- Postman
- PowerShell

---

## Architecture

The project follows a layered architecture pattern for better scalability, organization, and maintainability.

```bash
src/main/java
│
├── controller
├── service
├── repository
├── model
├── util
└── config
```

### Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Contains business logic |
| Repository | Handles database operations |
| Model | Represents database entities |
| Util | Utility and helper functions |

---

# How It Works

## URL Shortening Flow

Endpoint:

```http
POST /shorten
```

Execution flow:

1. The Controller receives the original URL.
2. The Service saves the URL into the database.
3. PostgreSQL generates an auto-increment ID.
4. The ID is converted into a Base62 string.
5. The generated short code is stored.
6. The API returns the shortened URL.

---

## Redirect Flow

Endpoint:

```http
GET /{code}
```

Execution flow:

1. The short code is received.
2. The Repository searches the database.
3. The API returns an HTTP 302 redirect.

---

# Base62 Encoding

The project uses Base62 encoding to generate short and unique URLs.

Character set:

```txt
a-z
A-Z
0-9
```

Example:

```txt
ID: 125
Short Code: cb
```

---

# Database Persistence

The application uses Spring Data JPA and Hibernate for ORM and database management.

Example entity:

```java
@Entity
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalUrl;

    private String shortCode;
}
```

---

# Running the Project

## Clone the repository

```bash
git clone https://github.com/your-username/your-repository.git
```

---

## Configure PostgreSQL

Create the database:

```sql
CREATE DATABASE shortener_db;
```

---

## Configure application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/shortener_db
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## Run the application

```bash
mvn spring-boot:run
```

---

# API Endpoints

## Create Short URL

```http
POST /shorten
```

### Request Body

```json
{
  "url": "https://google.com"
}
```

---

## Redirect to Original URL

```http
GET /abc123
```

---

# Concepts Applied

- REST API Development
- Layered Architecture
- Database Persistence
- Spring Boot Ecosystem
- JPA/Hibernate ORM
- Base62 Encoding
- HTTP Redirection
- Backend Best Practices

---

# Future Improvements

- Click analytics
- JWT authentication
- URL expiration
- Docker support
- Frontend interface
- Cloud deployment
- CI/CD pipeline

---

# Author

Kleslley Lima

Backend developer focused on Java, Spring Boot, and scalable API architecture.
