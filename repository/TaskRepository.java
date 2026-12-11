package javaBasics.designquestions.taskManagementSystem.repository;

import java.util.List;
import java.util.Optional;

import javaBasics.designquestions.taskManagementSystem.model.Task;

public interface TaskRepository {

    void save(Task task);

    Optional<Task> findById(Integer taskId);

    List<Task> findAll();

    void delete(Integer taskId);
}
