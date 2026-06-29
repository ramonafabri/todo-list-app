package com.ramonafabri.todo.ui;

import com.ramonafabri.todo.model.Priority;
import com.ramonafabri.todo.model.Task;
import com.ramonafabri.todo.model.TaskStatus;
import com.ramonafabri.todo.service.TodoService;

import java.util.ArrayList;
import java.util.List;

public class TodoAppEngine {

    private final UI ui;
    private final TodoService todoService;

    public TodoAppEngine(UI ui) {
        this.ui = ui;
        this.todoService = new TodoService();
    }

    public void run() {
        boolean isRunning = true;

        while (isRunning) {
            String input = ui.getCommand();
            String[] parts = input.split("\\|");

            String command = parts[0].trim();

            List<String> params = new ArrayList<>();

            for (int i = 1; i < parts.length; i++) {
                params.add(parts[i].trim());
            }

            switch (command) {

                case "add", "a" -> {

                    String title = String.valueOf(params.get(0));
                    String priority = String.valueOf(params.get(1));

                    todoService.addTask(title, Priority.valueOf(priority));
                    ui.printMessage("Task added successfully. ");
                }

                case "list", "l" ->{
                   List<Task> tasks = todoService.listTasks();
                   if (tasks.isEmpty()){
                        ui.printMessage("No tasks yet");
                   }

                    for (Task task : tasks) {
                        ui.printMessage(task.toString());
                    }
                }
                case "done" ->{
                    Long id = Long.valueOf(params.get(0));
                    todoService.doneTask(id);
                    ui.printMessage("Task with number " + id + " is done.");
                }
                case "delete" -> {
                    Long id = Long.valueOf(params.get(0));
                    todoService.deleteTask(id);
                    ui.printMessage("Task with number " + id + " is deleted.");
                }
                case "status" -> {
                    Long id = Long.valueOf(params.get(0));
                    TaskStatus status = TaskStatus.valueOf(params.get(1));

                    todoService.statusTask(id, status);
                    ui.printMessage("Task with number " + id + "is moved to status: " + status);
                }
                case "priority" -> {
                    Long id = Long.valueOf(params.get(0));
                    Priority priority = Priority.valueOf(params.get(1));

                    todoService.prioriesTask(id, priority);
                    ui.printMessage("Task with number " + id + "is priorised to: " + priority);
                }
                case "filter-status" -> {
                    TaskStatus status = TaskStatus.valueOf(params.get(0));

                    List<Task> tasks = todoService.filterStatus(status);

                    if (tasks.isEmpty()){
                        ui.printMessage("No task found");
                    }
                    for (Task task : tasks) {
                        ui.printMessage(task.toString());
                    }

                }
                case "filter-priority" -> {
                    Priority priority = Priority.valueOf(params.get(0));

                    List<Task> tasks = todoService.filterPriority(priority);

                    if (tasks.isEmpty()){
                        ui.printMessage("No task found");
                    }
                    for (Task task : tasks) {
                        ui.printMessage(task.toString());
                    }
                }
                case "search" -> {
                    String searchText = params.get(0);

                    List<Task> tasks = todoService.searchByTitle(searchText);

                    if (tasks.isEmpty()){
                        ui.printMessage("No task found");
                    }
                    for (Task task : tasks) {
                        ui.printMessage(task.toString());
                    }
                }
                case "quit", "q" -> isRunning = false;
            }
        }

        ui.close();
    }

}
