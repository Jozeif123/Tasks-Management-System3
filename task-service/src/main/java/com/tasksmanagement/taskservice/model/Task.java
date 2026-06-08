package com.tasksmanagement.taskservice.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

/**
 * The Task aggregate as owned by the Task Tracking bounded context.
 *
 * Per the Ch.2 design, Task stores a cross-context reference to the
 * assignee as a URI (e.g., /users/141) rather than embedding user
 * data. Subtasks and comments are internal to this aggregate and not
 * modelled here for the scope of the running project.
 */
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(name = "project_id", nullable = false)
    private Long projectId;

    /**
     * URI-style reference to the assigned user, e.g. "/users/141".
     * Stores the user as an explicit cross-context link rather than
     * a raw foreign key — see Ch.2 design decisions.
     */
    @Column(name = "assignee_uri", nullable = false, length = 255)
    private String assigneeUri;

    @Column(name = "assignee_id", nullable = false)
    private Long assigneeId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private Priority priority = Priority.MEDIUM;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private TaskStatus status = TaskStatus.TODO;

    @Column(name = "due_date")
    private OffsetDateTime dueDate;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    public Task() {
        // JPA
    }

    // Getters and setters ----------------------------------------------------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    public String getAssigneeUri() { return assigneeUri; }
    public void setAssigneeUri(String assigneeUri) { this.assigneeUri = assigneeUri; }
    public Long getAssigneeId() { return assigneeId; }
    public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }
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
