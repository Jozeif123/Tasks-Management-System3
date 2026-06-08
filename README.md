# Tasks Management System — Microservices

**Course:** Advanced Software Engineering — SDEV 4304
**Faculty of Information Technology — Islamic University of Gaza**
**Student:** Yousef Al-Qassabghli — ID **120210817**
**Supervisor:** Dr. Abdelkareem Alashqar
**Semester:** 2nd Semester 2025/2026

---

## Overview

The **Tasks Management System** is a web-based platform that lets individuals and teams
organise, assign, track, and complete tasks across multiple projects. The system follows
a microservices architecture using Domain-Driven Design.

This repository contains the **monorepo** implementation of two collaborating Spring Boot
microservices that demonstrate synchronous REST communication, independent deployment,
containerization, and CI/CD:

| Microservice  | Port  | Responsibility                                                | Storage |
|---------------|-------|---------------------------------------------------------------|---------|
| user-service  | 8081  | User identity, roles, public user view (User Management BC)   | H2 (in-memory) |
| task-service  | 8082  | Task lifecycle, assignment, status (Task Tracking BC)         | H2 (in-memory) |

The remaining three microservices from the design (Project, Notification, Reporting)
are fully documented in the project report and are intentionally out of scope for the
implementation phase — see Chapter 5 of the report for the contracts.

## Architecture

```
External Clients
       │  HTTPS
       ▼
 ┌────────────────────┐
 │   API Gateway      │   (Spring Cloud Gateway — design only)
 └─────────┬──────────┘
           │ REST/HTTP
   ┌───────┴────────┐
   ▼                ▼
┌───────────┐  ┌───────────┐
│   User    │◄─│   Task    │
│  Service  │  │  Service  │
│  :8081    │  │  :8082    │
└───────────┘  └───────────┘
```

When the Task Service receives `POST /api/tasks`, it synchronously calls
`GET /api/users/{id}/exists` on the User Service to verify that the assignee
actually exists and is active before persisting the task.

## Prerequisites

* JDK 17
* Maven 3.9+
* Docker Desktop (for the containerized run)

## Run locally (without Docker)

In two separate terminals:

```bash
# Terminal 1 — User Service
cd user-service
mvn spring-boot:run

# Terminal 2 — Task Service
cd task-service
mvn spring-boot:run
```

User Service starts on **http://localhost:8081** and Task Service on
**http://localhost:8082**.

## Run with Docker

```bash
# Build images and start both services
docker compose up --build

# Stop and remove
docker compose down
```

Both services run on the `tasks-net` bridge network so Task Service finds User
Service by container name (`http://user-service:8081`).

## Try the API

```bash
# 1. List the demo users (User Service seeds three on startup)
curl http://localhost:8081/api/users

# 2. Create a new task assigned to user 1
curl -X POST http://localhost:8082/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Implement login page",
    "description": "Build the login form with validation",
    "projectId": 10,
    "assignedUserId": 1,
    "priority": "HIGH",
    "dueDate": "2026-06-30T23:59:00Z"
  }'

# 3. List all tasks
curl http://localhost:8082/api/tasks

# 4. Move a task to IN_PROGRESS
curl -X PATCH http://localhost:8082/api/tasks/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "IN_PROGRESS", "updatedByUserId": 1}'
```

If you try to assign to a non-existent user, Task Service returns
`400 Bad Request — Assignee user 9999 does not exist`, proving the
synchronous validation call to User Service is working.

## CI/CD

`.github/workflows/ci.yml` runs on every push to `main`:

1. Builds and tests both microservices with Maven.
2. On a successful build, packages each service as a Docker image and pushes
   it to Docker Hub (tagged `latest` and with the commit SHA).

To enable image publishing, set two **GitHub Secrets** on the repository:

* `DOCKERHUB_USERNAME`
* `DOCKERHUB_TOKEN`   (a Docker Hub Personal Access Token)

## Project layout

```
tasks-management-microservices/
├── docker-compose.yml
├── .github/workflows/ci.yml
├── user-service/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/java/com/tasksmanagement/userservice/
│       ├── UserServiceApplication.java
│       ├── controller/UserController.java
│       ├── service/UserService.java
│       ├── repository/UserRepository.java
│       ├── model/{User, Role}.java
│       ├── dto/{CreateUserRequest, UserResponse, UserExistsResponse}.java
│       └── config/DataInitializer.java
└── task-service/
    ├── Dockerfile
    ├── pom.xml
    └── src/main/java/com/tasksmanagement/taskservice/
        ├── TaskServiceApplication.java
        ├── controller/TaskController.java
        ├── service/TaskService.java
        ├── repository/TaskRepository.java
        ├── client/{UserServiceClient, UserExistsDto}.java
        ├── model/{Task, TaskStatus, Priority}.java
        ├── dto/{CreateTaskRequest, UpdateTaskStatusRequest, TaskResponse}.java
        ├── exception/{UserValidationException, TaskNotFoundException, GlobalExceptionHandler}.java
        └── config/RestTemplateConfig.java
```

## License

Academic project — Islamic University of Gaza, 2025/2026.
