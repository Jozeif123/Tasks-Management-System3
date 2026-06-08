package com.tasksmanagement.taskservice.model;

/**
 * The four valid states of a Task, as documented in Chapter 2.
 * Transitions are validated inside Task Service.
 */
public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE,
    CANCELLED
}
