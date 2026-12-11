package javaBasics.designquestions;

import java.util.Scanner;

import javaBasics.designquestions.taskManagementSystem.model.Priority;
import javaBasics.designquestions.taskManagementSystem.model.Status;
import javaBasics.designquestions.taskManagementSystem.repository.InMemoryTaskRepository;
import javaBasics.designquestions.taskManagementSystem.repository.TaskRepository;
import javaBasics.designquestions.taskManagementSystem.service.TaskService;

public class TaskManager {

    public static void main(String[] args) {

        TaskRepository repository =
                new InMemoryTaskRepository();

        TaskService service =
                new TaskService(repository);

        try (Scanner sc = new Scanner(System.in)) {

            int taskId = 1;
            boolean running = true;

            while (running) {

                System.out.println("""

                        ===== TASK MANAGEMENT SYSTEM =====

                        1. Create Task
                        2. Display All Tasks
                        3. Display Tasks By Priority
                        4. Search Task
                        5. Update Task Status
                        6. Update Task Priority
                        7. Delete Task
                        8. Exit

                        Enter your choice:
                        """);

                int choice = sc.nextInt();

                switch (choice) {

                    case 1 -> {
                        service.createTask(
                                taskId++,
                                "Adding new feature",
                                "Upgrading Git",
                                Priority.HIGH
                        );
                    }

                    case 2 -> service.displayAllTasks();

                    case 3 -> service.displayTasksByPriority();

                    case 4 -> {
                        System.out.println("Enter Task ID:");
                        service.searchTask(sc.nextInt());
                    }

                    case 5 -> {
                        System.out.println("Enter Task ID:");
                        int id = sc.nextInt();

                        System.out.println(
                                "Enter Status (IN_PROGRESS, COMPLETED, CANCELLED):"
                        );

                        Status status = Status.valueOf(
                                sc.next().toUpperCase()
                        );

                        service.updateStatus(id, status);
                    }

                    case 6 -> {
                        System.out.println("Enter Task ID:");
                        int id = sc.nextInt();

                        System.out.println(
                                "Enter Priority (HIGH, MEDIUM, LOW):"
                        );

                        Priority priority = Priority.valueOf(
                                sc.next().toUpperCase()
                        );

                        service.updatePriority(id, priority);
                    }

                    case 7 -> {
                        System.out.println("Enter Task ID:");
                        service.deleteTask(sc.nextInt());
                    }

                    case 8 -> {
                        running = false;
                        System.out.println("Application stopped");
                    }

                    default -> System.out.println(
                            "Invalid choice. Try again."
                    );
                }
            }
        }
    }
}