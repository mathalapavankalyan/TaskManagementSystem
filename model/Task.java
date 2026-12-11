package javaBasics.designquestions.taskManagementSystem.model;

import java.time.LocalDateTime;

public class Task {

    private final Integer taskId;
    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private final LocalDateTime createdAt;

    public Task(Integer taskId, String title,
                String description, Priority priority) {

        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = Status.CREATED;
        this.createdAt = LocalDateTime.now();
    }

    public Integer getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void updateStatus(Status status) {
        this.status = status;
    }

    public void updatePriority(Priority priority) {
        this.priority = priority;
    }

    public void updateTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return """
                Task {
                    taskId = %d,
                    title = '%s',
                    description = '%s',
                    priority = %s,
                    status = %s,
                    createdAt = %s
                }
                """.formatted(
                    taskId, title, description,
                    priority, status, createdAt
                );
    }
}