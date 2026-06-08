package com.tasksmanagement.taskservice.exception;

/**
 * Thrown when User Service rejects an assignee, or is unreachable.
 * Mapped to HTTP 400 / 503 by GlobalExceptionHandler.
 */
public class UserValidationException extends RuntimeException {
    public UserValidationException(String message) {
        super(message);
    }
}
