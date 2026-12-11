package javaBasics.designquestions.taskManagementSystem.service;

import java.util.Comparator;
import java.util.List;

import javaBasics.designquestions.taskManagementSystem.model.Priority;
import javaBasics.designquestions.taskManagementSystem.model.Status;
import javaBasics.designquestions.taskManagementSystem.model.Task;
import javaBasics.designquestions.taskManagementSystem.repository.TaskRepository;

public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public void createTask(
            Integer taskId,
            String title,
            String description,
            Priority priority) {

        if (repository.findById(taskId).isPresent()) {
            throw new IllegalArgumentException(
                    "Task ID already exists"
            );
        }

        Task task = new Task(
                taskId, title, description, priority
        );

        repository.save(task);

        System.out.println("Task created successfully");
    }

    public void displayAllTasks() {

        List<Task> tasks = repository.findAll();

        if (tasks.isEmpty()) {
            System.out.println("No tasks available");
            return;
        }

        tasks.forEach(System.out::println);
    }

    public void displayTasksByPriority() {

        repository.findAll()
                .stream()
                .sorted(
                    Comparator.comparingInt(
                        task -> task.getPriority().getWeight()
                    )
                )
                .forEach(System.out::println);
    }

    public void searchTask(Integer taskId) {

        repository.findById(taskId)
                .ifPresentOrElse(
                    System.out::println,
                    () -> System.out.println("Task not found")
                );
    }

    public void updateStatus(Integer taskId, Status status) {

        Task task = repository.findById(taskId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Task not found")
                );

        task.updateStatus(status);

        System.out.println("Task updated successfully");
    }

    public void updatePriority(Integer taskId, Priority priority) {

        Task task = repository.findById(taskId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Task not found")
                );

        task.updatePriority(priority);

        System.out.println("Priority updated successfully");
    }

    public void deleteTask(Integer taskId) {

        if (repository.findById(taskId).isEmpty()) {
            System.out.println("Task not found");
            return;
        }

        repository.delete(taskId);

        System.out.println("Task deleted successfully");
    }
}