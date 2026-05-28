# Student Task Tracker

A beginner-friendly full-stack web application built with **Java Spring Boot**, **H2 (in-memory database)**, and **Thymeleaf**. Designed as a portfolio project for Java internship applications.

## Features
- User registration & login (Spring Security + BCrypt)
- Add, edit, delete tasks
- Mark tasks as complete / undo
- Priority levels (LOW / MEDIUM / HIGH)
- Due date support
- Filter by All / Pending / Completed
- Task statistics dashboard
- Clean, modern responsive UI

## Tech Stack
| Layer      | Technology                  |
|------------|-----------------------------|
| Backend    | Java 17, Spring Boot 3.2    |
| Security   | Spring Security 6           |
| Persistence| Spring Data JPA, Hibernate  |
| Database   | H2 (in-memory)              |
| Templates  | Thymeleaf                   |
| Build Tool | Maven                       |

## Project Structure
```
student-task-tracker/
├── pom.xml
└── src/main/
    ├── java/com/tasktracker/
    │   ├── StudentTaskTrackerApplication.java
    │   ├── config/
    │   │   └── SecurityConfig.java
    │   ├── controller/
    │   │   ├── AuthController.java
    │   │   └── TaskController.java
    │   ├── model/
    │   │   ├── Task.java
    │   │   └── User.java
    │   ├── repository/
    │   │   ├── TaskRepository.java
    │   │   └── UserRepository.java
    │   └── service/
    │       ├── TaskService.java
    │       └── UserService.java
    └── resources/
        ├── application.properties
        ├── static/css/style.css
        └── templates/
            ├── login.html
            ├── register.html
            ├── dashboard.html
            └── edit-task.html
```

## Setup Guide

### Prerequisites
- Java 17+ (`java -version`)
- Maven 3.8+ (`mvn -version`)

### Step 1 — Build the project
```bash
cd student-task-tracker
mvn clean install -DskipTests
```

### Step 2 — Run the application
```bash
mvn spring-boot:run
```

### Step 3 — Open in browser
Visit: [http://localhost:8080](http://localhost:8080)

Register a new account and start adding tasks!

### (Optional) H2 Console
You can view the in-memory database while the app is running:
- Console URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- JDBC URL: `jdbc:h2:mem:task_tracker_db`
- Username: `sa`
- Password: (leave empty)

## Screenshots
> Add after running the app locally.

## License
MIT
