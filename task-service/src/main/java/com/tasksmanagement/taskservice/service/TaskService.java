package com.tasksmanagement.taskservice.service;

import com.tasksmanagement.taskservice.client.UserServiceClient;
import com.tasksmanagement.taskservice.dto.CreateTaskRequest;
import com.tasksmanagement.taskservice.dto.TaskResponse;
import com.tasksmanagement.taskservice.dto.UpdateTaskStatusRequest;
import com.tasksmanagement.taskservice.exception.TaskNotFoundException;
import com.tasksmanagement.taskservice.model.Task;
import com.tasksmanagement.taskservice.model.TaskStatus;
import com.tasksmanagement.taskservice.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Application service for the Task aggregate.
 *
 * Coordinates task creation (including a synchronous call to User
 * Service to validate the assignee), status updates, and queries.
 */
@Service
public class TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository repository;
    private final UserServiceClient userServiceClient;

    public TaskService(TaskRepository repository, UserServiceClient userServiceClient) {
        this.repository = repository;
        this.userServiceClient = userServiceClient;
    }

    public TaskResponse createTask(CreateTaskRequest request) {
        // Synchronous validation against User Service (Ch.5 design).
        userServiceClient.verifyActiveUser(request.getAssignedUserId());**

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setProjectId(request.getProjectId());
        task.setAssigneeId(request.getAssignedUserId());
        task.setAssigneeUri("/users/" + request.getAssignedUserId());
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }
        task.setStatus(TaskStatus.TODO);
        task.setDueDate(request.getDueDate());

        Task saved = repository.save(task);
        log.info("Created task id={} assignedTo={}", saved.getId(), saved.getAssigneeId());
        return TaskResponse.from(saved);
    }

    public TaskResponse getTask(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        return TaskResponse.from(task);
    }

    public List<TaskResponse> listTasks() {
        return repository.findAll().stream()
                .map(TaskResponse::from)
                .collect(Collectors.toList());
    }

    public List<TaskResponse> tasksForProject(Long projectId) {
        return repository.findByProjectId(projectId).stream()
                .map(TaskResponse::from)
                .collect(Collectors.toList());
    }

    public TaskResponse updateStatus(Long id, UpdateTaskStatusRequest request) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        // In a real system we'd validate the transition (TODO -> IN_PROGRESS,
        // IN_PROGRESS -> DONE, etc.) — kept simple here.
        task.setStatus(request.getStatus());
        task.setUpdatedAt(OffsetDateTime.now());
        Task saved = repository.save(task);
        log.info("Task {} status changed to {} by user {}", id, request.getStatus(),
                request.getUpdatedByUserId());
        return TaskResponse.from(saved);
    }
}
