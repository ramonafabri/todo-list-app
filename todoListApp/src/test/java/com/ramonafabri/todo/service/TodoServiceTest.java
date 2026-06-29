package com.ramonafabri.todo.service;

import com.ramonafabri.todo.exception.TaskNotFoundException;
import com.ramonafabri.todo.model.Priority;
import com.ramonafabri.todo.model.Task;
import com.ramonafabri.todo.model.TaskStatus;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TodoServiceTest {

    @Test
    void addTask() {
        TodoService todoService = new TodoService();

        todoService.addTask("Buy milk", Priority.HIGH);

        List<Task> tasks = todoService.listTasks();

        assertEquals(1, tasks.size());
        assertEquals("Buy milk", tasks.get(0).getTitle());
        assertEquals(Priority.HIGH, tasks.get(0).getPriority());
        assertEquals(TaskStatus.TODO, tasks.get(0).getStatus());
    }

    @Test
    void doneTask() {
        TodoService todoService = new TodoService();
        todoService.addTask("Study Java", Priority.MEDIUM);
        Long id = todoService.listTasks().get(0).getId();

        todoService.doneTask(id);

        Task task = todoService.findById(id);

        assertEquals(TaskStatus.DONE, task.getStatus());
    }

    @Test
    void deleteTask() {
        TodoService todoService = new TodoService();
        todoService.addTask("Clean room", Priority.LOW);
        Long id = todoService.listTasks().get(0).getId();

        todoService.deleteTask(id);

        assertTrue(todoService.listTasks().isEmpty());
    }

    @Test
    void findByIdThrowsExceptionWhenTaskDoesNotExist() {
        TodoService todoService = new TodoService();

        assertThrows(TaskNotFoundException.class, () -> {
            todoService.findById(999L);
        });
    }

    @Test
    void statusTask() {
        TodoService todoService = new TodoService();
        todoService.addTask("Write README", Priority.MEDIUM);
        Long id = todoService.listTasks().get(0).getId();

        todoService.statusTask(id, TaskStatus.IN_PROGRESS);

        Task task = todoService.findById(id);

        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
    }

    @Test
    void prioriesTask() {
        TodoService todoService = new TodoService();
        todoService.addTask("Practice tests", Priority.LOW);
        Long id = todoService.listTasks().get(0).getId();

        todoService.prioriesTask(id, Priority.HIGH);

        Task task = todoService.findById(id);

        assertEquals(Priority.HIGH, task.getPriority());
    }

    @Test
    void filterStatus() {
        TodoService todoService = new TodoService();
        todoService.addTask("Buy milk", Priority.HIGH);
        todoService.addTask("Study Java", Priority.MEDIUM);
        Long id = todoService.listTasks().get(1).getId();
        todoService.statusTask(id, TaskStatus.IN_PROGRESS);

        List<Task> tasks = todoService.filterStatus(TaskStatus.IN_PROGRESS);

        assertEquals(1, tasks.size());
        assertEquals("Study Java", tasks.get(0).getTitle());
    }

    @Test
    void filterPriority() {
        TodoService todoService = new TodoService();
        todoService.addTask("Buy milk", Priority.HIGH);
        todoService.addTask("Clean room", Priority.LOW);

        List<Task> tasks = todoService.filterPriority(Priority.HIGH);

        assertEquals(1, tasks.size());
        assertEquals("Buy milk", tasks.get(0).getTitle());
    }

    @Test
    void searchByTitle() {
        TodoService todoService = new TodoService();
        todoService.addTask("Buy milk", Priority.HIGH);
        todoService.addTask("Clean room", Priority.LOW);

        List<Task> tasks = todoService.searchByTitle("milk");

        assertEquals(1, tasks.size());
        assertEquals("Buy milk", tasks.get(0).getTitle());
    }

    @Test
    void searchByTitleIgnoresUpperCaseAndLowerCase() {
        TodoService todoService = new TodoService();
        todoService.addTask("Buy milk", Priority.HIGH);

        List<Task> tasks = todoService.searchByTitle("MILK");

        assertEquals(1, tasks.size());
    }
}
