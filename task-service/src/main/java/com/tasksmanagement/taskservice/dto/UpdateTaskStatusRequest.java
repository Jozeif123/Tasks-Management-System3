package com.tasksmanagement.taskservice.dto;

import com.tasksmanagement.taskservice.model.TaskStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Request body for PATCH /api/tasks/{id}/status.
 */
public class UpdateTaskStatusRequest {

    @NotNull
    private TaskStatus status;

    @NotNull
    private Long updatedByUserId;

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public Long getUpdatedByUserId() { return updatedByUserId; }
    public void setUpdatedByUserId(Long updatedByUserId) { this.updatedByUserId = updatedByUserId; }
}
