package com.tasksmanagement.taskservice.controller;

import com.tasksmanagement.taskservice.dto.CreateTaskRequest;
import com.tasksmanagement.taskservice.dto.TaskResponse;
import com.tasksmanagement.taskservice.dto.UpdateTaskStatusRequest;
import com.tasksmanagement.taskservice.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST API for the Task Tracking bounded context.
 *
 * Endpoints (matching the API schema documented in Chapter 5):
 *   POST   /api/tasks                        — create a task
 *   GET    /api/tasks/{id}                   — retrieve a task
 *   GET    /api/tasks                        — list all tasks
 *   GET    /api/tasks/project/{projectId}    — list tasks for a project
 *   PATCH  /api/tasks/{id}/status            — update task status
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody CreateTaskRequest request) {
        TaskResponse created = service.createTask(request);
        return ResponseEntity.created(URI.create("/api/tasks/" + created.getTaskId())).body(created);
    }

    @GetMapping("/{id}")
    public TaskResponse get(@PathVariable Long id) {
        return service.getTask(id);
    }

    @GetMapping
    public List<TaskResponse> list() {
        return service.listTasks();
    }

    @GetMapping("/project/{projectId}")
    public List<TaskResponse> byProject(@PathVariable Long projectId) {
        return service.tasksForProject(projectId);
    }

    @PatchMapping("/{id}/status")
    public TaskResponse updateStatus(@PathVariable Long id,
                                     @Valid @RequestBody UpdateTaskStatusRequest request) {
        return service.updateStatus(id, request);
    }
}
