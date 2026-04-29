package Demo;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/todos")
public class TodoController {

    private List<Todo> todoList = new ArrayList<>();

    // 👉 GET all todos
    @GetMapping
    public List<Todo> getAllTodos() {
        return todoList;
    }

    // 👉 ADD todo
    private int counter = 1;

    @PostMapping
    public String addTodo(@RequestBody Todo todo) {
        todo.setId(counter++);
        todoList.add(todo);
        return "OK";
    }

    // 👉 DELETE todo
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable int id) {
        todoList.removeIf(t -> t.getId() == id);
        return "Todo Deleted";
    }

    // 👉 UPDATE todo
    @PutMapping("/{id}")
    public String updateTodo(@PathVariable int id, @RequestBody Todo updatedTodo) {

        for (Todo t : todoList) {
            if (t.getId() == id) {
                t.setTitle(updatedTodo.getTitle());
                t.setCompleted(updatedTodo.isCompleted());
                return "Updated Successfully";
            }
        }
        return "Todo Not Found";
    }
}
