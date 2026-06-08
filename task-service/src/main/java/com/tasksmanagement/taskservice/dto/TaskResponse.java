package com.tasksmanagement.taskservice.dto;

import com.tasksmanagement.taskservice.model.Priority;
import com.tasksmanagement.taskservice.model.Task;
import com.tasksmanagement.taskservice.model.TaskStatus;

import java.time.OffsetDateTime;

/**
 * Public view of a Task exposed via the REST API.
 */
public class TaskResponse {

    private Long taskId;
    private String title;
    private String description;
    private Long projectId;
    private Long assignedUserId;
    private String assigneeUri;
    private Priority priority;
    private TaskStatus status;
    private OffsetDateTime dueDate;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public static TaskResponse from(Task task) {
        TaskResponse r = new TaskResponse();
        r.taskId = task.getId();
        r.title = task.getTitle();
        r.description = task.getDescription();
        r.projectId = task.getProjectId();
        r.assignedUserId = task.getAssigneeId();
        r.assigneeUri = task.getAssigneeUri();
        r.priority = task.getPriority();
        r.status = task.getStatus();
        r.dueDate = task.getDueDate();
        r.createdAt = task.getCreatedAt();
        r.updatedAt = task.getUpdatedAt();
        return r;
    }

    // Getters / setters ------------------------------------------------------

    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    public Long getAssignedUserId() { return assignedUserId; }
    public void setAssignedUserId(Long assignedUserId) { this.assignedUserId = assignedUserId; }
    public String getAssigneeUri() { return assigneeUri; }
    public void setAssigneeUri(String assigneeUri) { this.assigneeUri = assigneeUri; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public OffsetDateTime getDueDate() { return dueDate; }
    public void setDueDate(OffsetDateTime dueDate) { this.dueDate = dueDate; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
