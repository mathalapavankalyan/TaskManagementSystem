package javaBasics.designquestions.taskManagementSystem.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javaBasics.designquestions.taskManagementSystem.model.Task;

public class InMemoryTaskRepository implements TaskRepository {

    private final Map<Integer, Task> tasks = new HashMap<>();

    @Override
    public void save(Task task) {
        tasks.put(task.getTaskId(), task);
    }

    @Override
    public Optional<Task> findById(Integer taskId) {
        return Optional.ofNullable(tasks.get(taskId));
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public void delete(Integer taskId) {
        tasks.remove(taskId);
    }
}