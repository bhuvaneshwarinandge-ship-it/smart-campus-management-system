# Smart Campus Management System

A role-based web application for managing campus activities, with Admin, Faculty, Student and Parent roles.

## Features
- Registration, JWT login, password reset and admin approval
- Students, faculty, parents, classes and subjects
- Attendance (with Google Sheets export and sync), timetable, exams and grades
- Assignments, submissions, grading and notes
- Fee records and payments
- Messages, notifications, class posts and discussions
- Profiles, skills, career roadmap, file uploads and reports

## Tech stack
- **Backend:** Java, Spring Boot, Spring Security, JWT, Spring Data JPA, Hibernate
- **Database:** MySQL
- **Frontend:** HTML, CSS, JavaScript (built with AI assistance)

## Project structure
```
Managementsystem/        Spring Boot REST API
smart-campus-frontend/   Web interface
```

## Getting started

### Prerequisites
Java 17 or higher, MySQL and Python 3.

### 1. Database
```sql
CREATE DATABASE my_database;
```
Set your MySQL username and password in `Managementsystem/src/main/resources/application.properties`. Do not commit real passwords.

### 2. Backend
```bash
cd Managementsystem
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

After the first start, add the roles if they are missing:
```sql
USE my_database;
INSERT INTO roles(name) VALUES ('ROLE_ADMIN'),('ROLE_FACULTY'),('ROLE_STUDENT'),('ROLE_PARENT');
```

### 3. Frontend
Set the backend address in `smart-campus-frontend/config.js` to match your `server.port` (default 8080). Then:
```bash
cd smart-campus-frontend
python -m http.server 3000
```
Open http://localhost:3000.

Google Sheets and email features need your own credentials, which are not included in this repository.

## Known limitations
This is a learning project and is not ready for production. Access control on some endpoints (registration roles, password reset and admin approval) still needs to be tightened.

## Author
Bhuvaneshwari Nandge
