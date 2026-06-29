import com.ramonafabri.todo.ui.ConsoleUI;
import com.ramonafabri.todo.ui.TodoAppEngine;

public class TodoListApp {

    public static void main(String[] args) {
        TodoAppEngine todoAppEngine = new TodoAppEngine(new ConsoleUI());
        todoAppEngine.run();
    }
}
