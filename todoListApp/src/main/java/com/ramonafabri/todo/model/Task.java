package com.ramonafabri.todo.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task {

    private static long nextId = 1;

    private Long id;

    private String title;

    private String description;

    private TaskStatus status;

    private Priority priority;

    private LocalDateTime created_at;

    private LocalDate dueDate;


    public Task (String title, Priority priority){
        this.id = nextId;
        nextId++;
        this.title = title;
        this.status = TaskStatus.TODO;
        this.priority = priority;
        this.created_at = LocalDateTime.now();
    }

    public Task (String title, String description, TaskStatus status, Priority priority, LocalDate dueDate){
        this.id = nextId;
        nextId++;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.created_at = LocalDateTime.now();
        this.dueDate = dueDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public static long getNextId() {
        return nextId;
    }

    public static void setNextId(long nextId) {
        Task.nextId = nextId;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", priority=" + priority +
                ", created_at=" + created_at +
                ", dueDate=" + dueDate +
                '}';
    }
}
