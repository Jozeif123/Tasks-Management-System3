package com.tasksmanagement.taskservice.client;

/**
 * Mirror of UserExistsResponse returned by User Service's
 * GET /api/users/{id}/exists endpoint. Defined in this service
 * to avoid sharing a domain library across service boundaries —
 * see Ch.5 design notes on contract sharing.
 */
public class UserExistsDto {

    private Long userId;
    private boolean exists;
    private boolean active;

    public UserExistsDto() { }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public boolean isExists() { return exists; }
    public void setExists(boolean exists) { this.exists = exists; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
