package com.tasksmanagement.userservice.dto;

/**
 * Lightweight payload returned by GET /api/users/{id}/exists.
 * Used by Task Service to validate a user before assigning a task.
 */
public class UserExistsResponse {

    private Long userId;
    private boolean exists;
    private boolean active;

    public UserExistsResponse() { }

    public UserExistsResponse(Long userId, boolean exists, boolean active) {
        this.userId = userId;
        this.exists = exists;
        this.active = active;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public boolean isExists() { return exists; }
    public void setExists(boolean exists) { this.exists = exists; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
