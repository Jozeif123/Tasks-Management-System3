package com.tasksmanagement.taskservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Task Service microservice.
 *
 * The Task Service owns the Task Tracking bounded context — the
 * core context of the Tasks Management System. It manages the full
 * task lifecycle (creation, assignment, status transitions, priority,
 * deadlines) and synchronously calls the User Service to validate
 * that an assignee exists before persisting a new task.
 */
@SpringBootApplication
public class TaskServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskServiceApplication.class, args);
    }
}
