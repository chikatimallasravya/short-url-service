# Mini URL Shortener - Spring Boot Backend

A simple URL Shortener backend application built using:

- Spring Boot
- Spring Web
- Spring Data JPA
- H2 In-Memory Database
- Lombok

This application allows users to:

- Convert a long URL into a short URL
- Redirect short URLs to original URLs
- Track click count
- View stored URL mappings
- Inspect data using the H2 console

---

# Project Architecture

```text
Controller Layer
       ↓
Service Layer
       ↓
Repository Layer
       ↓
H2 In-Memory Database
```

---

# Technologies Used

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.3.5 |
| Spring Data JPA | Latest |
| H2 Database | Latest |
| Gradle | Latest |
| Lombok | Latest |

---

# Project Structure

```text
src/main/java/com/spring/shorturl

├── controller
│   └── UrlController.java
│
├── dto
│   ├── UrlRequest.java
│   └── UrlResponse.java
│
├── entity
│   └── UrlMapping.java
│
├── repository
│   └── UrlRepository.java
│
├── service
│   ├── UrlService.java
│   └── UrlServiceImpl.java
│
└── ShorturlApplication.java
```

---

# Features

- Generate short URLs
- Redirect to original URLs
- Track click counts
- Store URL mappings in H2 DB
- REST APIs
- Clean layered architecture
- Validation support

---

# API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/url/shorten` | Generate short URL |
| GET | `/{shortCode}` | Redirect to original URL |
| GET | `/api/url/list` | View all URL mappings |

---

# Setup Instructions

## 1. Clone the Repository

```bash
git clone <repository-url>
```

Example:

```bash
git clone https://github.com/your-username/shorturl.git
```

---

## 2. Open Project

Open the project using:

- IntelliJ IDEA
- VS Code
- Eclipse

---

## 3. Build the Project

Run:

```bash
./gradlew build
```

For Windows:

```bash
gradlew.bat build
```

---

## 4. Run the Application

Run using Gradle:

```bash
./gradlew bootRun
```

OR run directly from IDE:

```text
Run -> ShorturlApplication
```

---

# Application Running

Once application starts successfully:

```text
Tomcat started on port 8080
```

Application URL:

```text
http://localhost:8080
```

---

# H2 Database Console

The application uses an H2 in-memory database.

## Open H2 Console

Open browser:

```text
http://localhost:8080/h2-console
```

---

# H2 Login Details

Use the following:

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:urlshortenerdb` |
| Username | `sa` |
| Password | leave empty |

Click:

```text
Connect
```

---

# Database Table

The application automatically creates:

```text
URL_MAPPING
```

---

# Check Data in H2

Run SQL query:

```sql
SELECT * FROM URL_MAPPING;
```

Example output:

| ID | LONG_URL | SHORT_CODE | CLICK_COUNT |
|---|---|---|---|
| 1 | https://www.google.com | Ab12Xy | 3 |

---

# Postman Testing

---

# 1. Generate Short URL

## Request

### Method

```text
POST
```

### URL

```text
http://localhost:8080/api/url/shorten
```

### Headers

```text
Content-Type: application/json
```

### Body

Select:

```text
Body -> raw -> JSON
```

Add:

```json
{
  "longUrl": "https://www.google.com"
}
```

---

# Response

Example:

```json
{
  "shortUrl": "http://localhost:8080/Ab12Xy"
}
```

---

# 2. Test Redirect

Open generated short URL in browser:

```text
http://localhost:8080/Ab12Xy
```

Expected result:

- Automatically redirects to:

```text
https://www.google.com
```

---

# 3. Verify Click Count

Every redirect increases click count by 1.

---

# 4. View All Stored URLs

## Request

### Method

```text
GET
```

### URL

```text
http://localhost:8080/api/url/list
```

---

# Response Example

```json
[
  {
    "id": 1,
    "longUrl": "https://www.google.com",
    "shortCode": "Ab12Xy",
    "clickCount": 2
  }
]
```

---

# application.yml

```yaml
spring:
  application:
    name: shorturl

  datasource:
    url: jdbc:h2:mem:urlshortenerdb
    driver-class-name: org.h2.Driver
    username: sa
    password:

  h2:
    console:
      enabled: true
      path: /h2-console

  jpa:
    hibernate:
      ddl-auto: update

    show-sql: true

    properties:
      hibernate:
        format_sql: true

server:
  port: 8080
```

---

# Important Classes

| Class | Responsibility |
|---|---|
| UrlController | Handles REST APIs |
| UrlService | Business logic |
| UrlRepository | Database operations |
| UrlMapping | Entity class |
| UrlRequest | Request DTO |
| UrlResponse | Response DTO |

---

# Short URL Generation Logic

The application:

1. Generates a random 6-character code
2. Checks DB for duplicates
3. Stores mapping in DB
4. Returns generated short URL

Example:

```text
https://www.google.com
↓
http://localhost:8080/Ab12Xy
```

---

# Click Count Tracking

Whenever a short URL is accessed:

1. URL mapping is retrieved
2. Click count is incremented
3. Redirect happens

---

# Validation

The application validates:

- Empty URLs
- Null request body

Example validation:

```java
@NotBlank
private String longUrl;
```

---

# Future Improvements

Possible enhancements:

- Custom aliases
- URL expiration
- Redis caching
- Swagger/OpenAPI
- Global exception handling
- JWT authentication
- Analytics dashboard
- Docker support
- MySQL/PostgreSQL integration

---

# Sample Workflow

```text
User sends long URL
        ↓
Backend generates short code
        ↓
Stores mapping in H2 DB
        ↓
Returns short URL
        ↓
User accesses short URL
        ↓
Application redirects to original URL
        ↓
Click count updated
```

---

# Common Issues

---

## H2 Console Not Opening

Ensure:

```yaml
spring:
  h2:
    console:
      enabled: true
```

---

## Port Already in Use

Change:

```yaml
server:
  port: 8081
```

---

## Application Not Starting

Ensure:

- Java 17 installed
- Gradle dependencies downloaded
- Internet connection available

Check Java version:

```bash
java -version
```
