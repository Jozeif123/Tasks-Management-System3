package com.tasksmanagement.userservice.controller;

import com.tasksmanagement.userservice.dto.CreateUserRequest;
import com.tasksmanagement.userservice.dto.UserExistsResponse;
import com.tasksmanagement.userservice.dto.UserResponse;
import com.tasksmanagement.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST API for the User Management bounded context.
 *
 * Endpoints implemented (matching the API schema documented
 * in Chapter 5 of the project):
 *   POST   /api/users               — register a new user
 *   GET    /api/users/{id}          — retrieve a user
 *   GET    /api/users               — list all users
 *   GET    /api/users/{id}/exists   — existence check for other services
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody CreateUserRequest request) {
        UserResponse created = service.createUser(request);
        return ResponseEntity.created(URI.create("/api/users/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public UserResponse get(@PathVariable Long id) {
        return service.getUser(id);
    }

    @GetMapping
    public List<UserResponse> list() {
        return service.listUsers();
    }

    @GetMapping("/{id}/exists")
    @ResponseStatus(HttpStatus.OK)
    public UserExistsResponse exists(@PathVariable Long id) {
        return service.checkExists(id);
    }
}
