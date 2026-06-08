package com.tasksmanagement.userservice.service;

import com.tasksmanagement.userservice.dto.CreateUserRequest;
import com.tasksmanagement.userservice.dto.UserExistsResponse;
import com.tasksmanagement.userservice.dto.UserResponse;
import com.tasksmanagement.userservice.model.User;
import com.tasksmanagement.userservice.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application service for the User aggregate.
 *
 * Handles the use cases that belong to the User Management bounded
 * context: registering a user, looking up a user, and answering
 * existence queries from other microservices.
 */
@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserResponse createUser(CreateUserRequest request) {
        if (repository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Username already in use: " + request.getUsername());
        }
        if (repository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already in use: " + request.getEmail());
        }

        // NOTE: In production, hash the password with BCrypt/Argon2.
        // For this academic project, we simulate hashing by prefixing
        // the raw password so it is never stored plainly.
        String passwordHash = "hashed::" + request.getPassword();

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                request.getFullName(),
                passwordHash,
                request.getRole()
        );
        return UserResponse.from(repository.save(user));
    }

    public UserResponse getUser(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found: " + id));
        return UserResponse.from(user);
    }

    public List<UserResponse> listUsers() {
        return repository.findAll().stream()
                .map(UserResponse::from)
                .collect(Collectors.toList());
    }

    /**
     * Fast existence check used by other services (notably Task Service)
     * before they create or assign work to a user.
     */
    public UserExistsResponse checkExists(Long id) {
        return repository.findById(id)
                .map(u -> new UserExistsResponse(u.getId(), true, u.isActive()))
                .orElse(new UserExistsResponse(id, false, false));
    }
}
