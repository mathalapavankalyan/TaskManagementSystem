# Task Management System

A console-based Task Management System built using **Core Java**, demonstrating object-oriented programming, clean code practices, and low-level design (LLD) principles.

The application allows users to create, manage, search, prioritize, and delete tasks through a simple menu-driven interface.

## Features

- **Create Tasks** – Create tasks with a unique ID, title, description, and priority.
- **View All Tasks** – Display all available tasks.
- **Priority-Based Listing** – View tasks sorted by priority (HIGH, MEDIUM, LOW).
- **Search Tasks** – Retrieve a task using its unique ID.
- **Update Task Status** – Change the status of an existing task.
- **Update Task Priority** – Modify the priority of an existing task.
- **Delete Tasks** – Remove tasks using their unique ID.
- **Duplicate ID Validation** – Prevent creating tasks with an existing ID.
- **Task Timestamps** – Automatically capture the task creation time.

## Tech Stack

- **Language:** Java
- **Java Concepts:** OOP, Encapsulation, Abstraction, Interfaces, Enums, Exception Handling, Optional, Streams, Lambda Expressions
- **Collections:** HashMap, List
- **Date & Time:** Java Time API (`LocalDateTime`)

## Project Structure

```text
TaskManagementSystem/
│
├── model/
│   ├── Task.java
│   ├── Priority.java
│   └── Status.java
│
├── repository/
│   ├── TaskRepository.java
│   └── InMemoryTaskRepository.java
│
├── service/
│   └── TaskService.java
│
└── TaskManager.java
```

## Design Overview

The application follows a layered structure to separate responsibilities.

### 1. Model Layer

Represents the core domain entities.

**Task**
- Task ID
- Title
- Description
- Priority
- Status
- Creation Timestamp

**Priority**
- HIGH
- MEDIUM
- LOW

**Status**
- CREATED
- IN_PROGRESS
- COMPLETED
- CANCELLED

### 2. Repository Layer

Responsible for task storage and retrieval.

- `TaskRepository` defines the contract for task persistence.
- `InMemoryTaskRepository` implements the repository using a `HashMap<Integer, Task>`.

The repository abstraction keeps the service layer independent of the underlying storage implementation.

### 3. Service Layer

`TaskService` contains the business logic.

Responsibilities include:
- Creating tasks and validating duplicate IDs.
- Retrieving tasks.
- Sorting tasks based on priority.
- Updating task status and priority.
- Deleting tasks.

### 4. Application Layer

`TaskManager` acts as the entry point of the application.

It initializes the repository and service, and provides a menu-driven interface for interacting with the system.

## Design Principles & Concepts

This project demonstrates practical application of:

- **Encapsulation:** Task attributes are maintained through controlled access and update methods.
- **Abstraction:** Repository operations are defined through an interface.
- **Dependency Injection:** `TaskService` receives its repository dependency through its constructor.
- **Separation of Concerns:** Model, repository, service, and application responsibilities are separated.
- **Polymorphism:** Repository implementations can be substituted through the repository interface.
- **Java Streams:** Used for priority-based task sorting.
- **Optional:** Used to represent potentially missing tasks.

## Getting Started

### Prerequisites

- Java 17 or later
- Any Java IDE (IntelliJ IDEA, Eclipse, or VS Code) or a terminal.

### Clone the Repository

```bash
git clone https://github.com/mathalapavankalyan/TaskManagementSystem.git
```

### Navigate to the Project

Open the project in your preferred Java IDE.

### Run the Application

Run the `TaskManager.java` class containing the `main()` method.

Alternatively, compile and execute it from the terminal using your IDE's configured source root or package structure.

## Storage

The current implementation uses an in-memory `HashMap` for storing tasks.

**Note:** Tasks are not persisted between application executions. The data is lost when the application terminates.

## Future Enhancements

- Add task due dates.
- Introduce task filtering by status.
- Implement persistent storage using a database.
- Add automated ID generation.
- Introduce unit tests for service and repository layers.
- Improve input validation and exception handling.

## Learning Objectives

This project was developed to strengthen practical understanding of:

- Object-Oriented Programming in Java.
- Low-Level Design and class responsibility identification.
- Interface-based programming.
- Dependency Injection.
- Java Collections Framework.
- Java 8+ features such as Streams, Lambdas, and Optional.
- Writing maintainable and extensible code.

---

**Author:** [Pavan Kalyan](https://github.com/mathalapavankalyan)

**Repository:** [TaskManagementSystem](https://github.com/mathalapavankalyan/TaskManagementSystem)
