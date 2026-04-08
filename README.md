# SGY - Learning Management System (LMS) Backend

A robust, scalable Spring Boot backend for an LMS, featuring JWT authentication, role-based access control (RBAC), and full CRUD for users, courses, and enrollments.

## Features
- **JWT Authentication**: Secure stateless authentication using `kshitij_SCAI` as the secret key.
- **Role-Based Access Control**: Separate permissions for `ROLE_USER` and `ROLE_ADMIN`.
- **Global Exception Handling**: Structured JSON error responses for all API failures.
- **Clean Architecture**: Industry-standard DTOs, Services, and Repositories.

---

## Getting Started

### Prerequisites
- Java 21
- Maven (included as `mvnw`)
- MySQL Database

### Configuration
Update `src/main/resources/application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sgy
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Running the App
```bash
./mvnw spring-boot:run
```

---

## API Documentation

### 1. Authentication (`/api/auth`)

#### Register User
`POST /api/auth/register`
- **Payload**:
  ```json
  {
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "ROLE_USER" 
  }
  ```
- **Response**: Returns `token`, `userId`, and `role`.

#### Login
`POST /api/auth/login`
- **Payload**:
  ```json
  {
    "email": "john@example.com",
    "password": "password123"
  }
  ```
- **Response**: Returns `token`. Use this token in the `Authorization: Bearer <token>` header for other requests.

---

### 2. User Management (`/api/users`)
*Requires Authentication*

#### Get All Users
`GET /api/users`

#### Update User
`PUT /api/users/{id}`
- **Payload**:
  ```json
  {
    "name": "John Updated",
    "password": "newpassword123"
  }
  ```

---

### 3. Course Management (`/api/courses`)

#### Get All Courses (Public)
`GET /api/courses`

#### Create Course (Requires Auth)
`POST /api/courses`
- **Payload**:
  ```json
  {
    "title": "Spring Boot Mastery",
    "description": "Learn Spring Boot from scratch.",
    "instructor": "Kshitij"
  }
  ```

---

### 4. Enrollments (`/api/enrollments`)
*Requires Authentication*

#### Enroll in a Course
`POST /api/enrollments/{courseId}`
- **Payload**: Empty (Authenticated user is automatically mapped).

#### Get My Enrollments
`GET /api/enrollments/my-courses`
- **Response**: List of courses the current user is enrolled in.

---

## Key Security Details
- **Secret Key**: `kshitij_SCAI` (Hashed to 256-bit for HMAC-SHA256).
- **Default Role**: `ROLE_USER`.
- **Admin Access**: Endpoints starting with `/api/admin/` (or specific POST/PUT operations) can be restricted further in `SecurityConfig.java`.
