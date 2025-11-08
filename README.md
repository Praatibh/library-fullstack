# Library Management System

This is a complete Java-based Library Management System backend built with Spring Boot.

## Project Structure

```
library-management-system
├── pom.xml
└── src
    └── main
        ├── java
        │   └── com
        │       └── library
        │           └── management
        │               ├── LibraryManagementSystemApplication.java
        │               ├── config
        │               │   ├── JwtRequestFilter.java
        │               │   ├── SecurityConfig.java
        │               │   └── StudentSecurity.java
        │               ├── controller
        │               │   ├── AdminController.java
        │               │   ├── BookController.java
        │               │   ├── IssueController.java
        │               │   └── StudentController.java
        │               ├── exception
        │               ├── model
        │               │   ├── Admin.java
        │               │   ├── Book.java
        │               │   ├── DashboardStats.java
        │               │   ├── Defaulter.java
        │               │   ├── IssuedBook.java
        │               │   ├── LoginRequest.java
        │               │   ├── LoginResponse.java
        │               │   └── Student.java
        │               ├── repository
        │               │   ├── AdminRepository.java
        │               │   ├── BookRepository.java
        │               │   ├── DefaulterRepository.java
        │               │   ├── IssuedBookRepository.java
        │               │   └── StudentRepository.java
        │               ├── service
        │               │   ├── BookService.java
        │               │   ├── BookServiceImpl.java
        │               │   ├── DashboardService.java
        │               │   ├── DashboardServiceImpl.java
        │               │   ├── DefaulterService.java
        │               │   ├── DefaulterServiceImpl.java
        │               │   ├── IssueService.java
        │               │   ├── IssueServiceImpl.java
        │               │   ├── StudentService.java
        │               │   ├── StudentServiceImpl.java
        │               │   └── UserDetailsServiceImpl.java
        │               └── util
        │                   └── JwtUtil.java
        └── resources
            ├── application.properties
            └── schema.sql
```

## API Endpoints

### Admin Endpoints

- `POST /api/admin/login`: Admin authentication
- `GET /api/admin/dashboard`: Get dashboard stats
- `POST /api/books/add`: Add new book
- `PUT /api/books/update/{bookId}`: Update book details
- `DELETE /api/books/delete/{bookId}`: Delete book
- `GET /api/books/all`: Get all books
- `POST /api/students/add`: Add new student
- `GET /api/students/all`: Get all students
- `PUT /api/students/update/{studentId}`: Update student
- `DELETE /api/students/delete/{studentId}`: Delete student
- `POST /api/issue/book`: Issue book to student
- `GET /api/issue/all`: View all issued books
- `POST /api/return/book`: Return issued book
- `GET /api/defaulters`: Get defaulters list

### Student Endpoints

- `POST /api/student/login`: Student authentication
- `GET /api/student/books/available`: Get available books
- `GET /api/student/issued-books`: View issued books
- `GET /api/student/profile`: View profile and dues

## Setup and Execution

1.  **Database Setup**:
    -   Install MySQL.
    -   Create a database named `library_management`.
    -   Run the `schema.sql` script to create the tables.
    -   Update the `application.properties` file with your MySQL username and password.

2.  **Run the application**:
    -   You can run the application from your IDE by running the `LibraryManagementSystemApplication` class.
    -   Alternatively, you can build the project using Maven and run the JAR file:
        ```bash
        mvn clean install
        java -jar target/management-0.0.1-SNAPSHOT.jar
        ```

## Sample API Requests (cURL)

### Admin Login

```bash
cURL -X POST http://localhost:8080/api/admin/login -H "Content-Type: application/json" -d '{
    "username": "admin",
    "password": "password"
}'
```

### Add a new book (Requires Admin Token)

```bash
cURL -X POST http://localhost:8080/api/books/add -H "Content-Type: application/json" -H "Authorization: Bearer <ADMIN_TOKEN>" -d '{
    "name": "The Lord of the Rings",
    "author": "J.R.R. Tolkien",
    "quantity": 10,
    "available_copies": 10,
    "category": "Fantasy",
    "publication_date": "1954-07-29"
}'
```
