package com.ramonafabri.todo.service;

import com.ramonafabri.todo.exception.TaskNotFoundException;
import com.ramonafabri.todo.model.Priority;
import com.ramonafabri.todo.model.Task;
import com.ramonafabri.todo.model.TaskStatus;

import java.util.ArrayList;
import java.util.List;

public class TodoService {

    private List<Task> taskList = new ArrayList<>();

    public void addTask(String title, Priority priority) {
        Task task = new Task(title, priority);
        taskList.add(task);
    }

    public List<Task> listTasks() {
        return taskList;
    }

    public void doneTask(Long id) {
        Task task = findById(id);
        task.setStatus(TaskStatus.DONE);
    }

    public Task findById(Long id) {
        for (Task task : taskList) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        throw new TaskNotFoundException("Task not found with this id number: " + id);
    }

    public void deleteTask(Long id) {
        Task task = findById(id);
        taskList.remove(task);
    }

    @Override
    public String toString() {
        return "TodoService{" +
                "taskList=" + taskList +
                '}';
    }

    public void statusTask(Long id, TaskStatus status) {

        Task task = findById(id);

        if (status.equals(TaskStatus.IN_PROGRESS)) {
            task.setStatus(TaskStatus.IN_PROGRESS);
        }
        if (status.equals(TaskStatus.DONE)) {
            task.setStatus(TaskStatus.DONE);
        }
        if (status.equals(TaskStatus.TODO)) {
            task.setStatus(TaskStatus.TODO);
        }

    }

    public void prioriesTask(Long id, Priority priority) {

        Task task = findById(id);

        if (priority.equals(Priority.LOW)) {
            task.setPriority(Priority.LOW);
        }
        if (priority.equals(Priority.MEDIUM)) {
            task.setPriority(Priority.MEDIUM);
        }
        if (priority.equals(Priority.HIGH)) {
            task.setPriority(Priority.HIGH);
        }


    }

    public List<Task> filterStatus(TaskStatus status) {

        List<Task> filteredTasklist = new ArrayList<>();

        for (Task task : taskList) {
            if (task.getStatus().equals(status)) {
                filteredTasklist.add(task);
            }
        }
        return filteredTasklist;
    }

    public List<Task> filterPriority(Priority priority) {

        List<Task> filteredTasklist = new ArrayList<>();
        for (Task task : taskList) {
            if (task.getPriority().equals(priority)) {
                filteredTasklist.add(task);
            }
        }
        return filteredTasklist;
    }

    public List<Task> searchByTitle(String searchText) {

        List<Task> searchedTaskList = new ArrayList<>();

        for (Task task : taskList) {
            if (task.getTitle().toLowerCase().contains(searchText.toLowerCase())) {
                searchedTaskList.add(task);
            }
        }
        return searchedTaskList;
    }
}
