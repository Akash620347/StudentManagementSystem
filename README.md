# Student Management System

A RESTful API built with Java and Spring Boot for a Student Management System. This project demonstrates backend development skills including setting up a structured application (Entity, Repository, Service, Controller), database interactions using JPA with Hibernate (PostgreSQL), and applying basic authentication using Spring Security.

## Technologies Used
- Java 21
- Spring Boot 3.2.5
- Spring Data JPA (Hibernate)
- PostgreSQL
- Spring Security
- Lombok
- Swagger / OpenAPI 3.0
- JUnit 5 & Mockito (for Unit Tests)

## Requirements
- Java 21 or higher
- Maven 3.6+
- PostgreSQL server running locally or accessible.

## Setup Instructions

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd student-management-system
   ```

2. **Database Configuration**
   - Ensure PostgreSQL is running.
   - Create a database named `student_db`:
     ```sql
     CREATE DATABASE student_db;
     ```
   - If your PostgreSQL credentials are not `postgres`/`password`, update them in `src/main/resources/application.yml`.

3. **Build the Project**
   Using Maven wrapper or standard Maven:
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   Alternatively, you can run the `StudentManagementSystemApplication` class directly from your IDE.

   The application will start on port `8080`.

## API Documentation (Swagger)

Once the application is running, you can access the interactive API documentation and test the endpoints via Swagger UI:

- **Swagger UI URL:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- **API Docs URL:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Authentication Details

The API utilizes Basic Authentication.

### Admin Access
- Endpoints under `/api/admin/**` require Admin credentials.
- **Username:** `admin`
- **Password:** `password`

### Student Access
- Endpoints under `/api/students/**` require Student credentials.
- **Username:** `<student_code>` (e.g., `STU001`)
- **Password:** `<date_of_birth>` in `yyyy-MM-dd` format (e.g., `2000-01-01`).

## Testing the APIs

You can use the provided Swagger UI to test the endpoints, or import a Postman collection.

**Example Admin Flow:**
1. `POST /api/admin/students` -> Create a student (requires Basic Auth with admin:password).
2. `POST /api/admin/courses` -> Create a course.
3. `POST /api/admin/students/{studentId}/courses/{courseId}` -> Assign the course to the student.

**Example Student Flow:**
1. `GET /api/students/profile` -> Fetch the logged-in student's profile (requires Basic Auth with studentCode:DOB).
2. `PUT /api/students/profile` -> Update student details.
3. `DELETE /api/students/courses/{courseId}` -> Leave a course.
