package com.tasksmanagement.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the User Service microservice.
 *
 * The User Service owns the User Management bounded context of the
 * Tasks Management System. It is responsible for user identity,
 * authentication, and the public "User" model that other services
 * reference by URI (for example, Task Service stores assigneeId
 * as /users/{id}).
 */
@SpringBootApplication
public class UserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}
