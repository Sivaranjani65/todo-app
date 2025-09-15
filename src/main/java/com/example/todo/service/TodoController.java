package com.example.todo.service;

import com.example.todo.Task;
//import com.example.todo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoServiceImpl todoService;

    public TodoController(TodoServiceImpl todoService) {
        this.todoService = todoService;
    }

    /*@GetMapping
    public List<Task> getAllTodos() {
        return todoService.getAllTodos();
    }*/

    @GetMapping
    public Page<Task> getAllTodos(Pageable pageable) {
        return todoService.getAllTodos(pageable);
    }


    @GetMapping("/{id}")
    public Task getTodoById(@PathVariable Integer id) {
        return todoService.getTodoById(id);
                //.orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
    }

    /* @GetMapping("/{id}")
    public ResponseEntity<Task> getTodoById(@PathVariable Integer id) {
        return todoService.getTodoById(id)
                .map(todo -> ResponseEntity.ok(todo))   // ✅ found → 200 OK
                .orElse(ResponseEntity.notFound().build()); // ❌ not found → 404
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTodoById(@PathVariable Integer id) {
        return todoService.getTodoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/

    /*@PostMapping
    public Task createTodo(@RequestBody Task todo) {
        return todoService.createTodo(todo);
    }*/

   /* @PostMapping
    public Task createTodo(@Valid @RequestBody Task todo) {
        return todoService.createTodo(todo);
    }

    @PutMapping("/{id}")
    public Task updateTodo(@PathVariable Integer id, @Valid @RequestBody Task updatedTodo) {
        return todoService.updateTodo(id, updatedTodo);
    }*/


    @PostMapping
    public Task createTodo(@Valid @RequestBody Task todoDTO) {
        Task task = new Task(todoDTO.getTitle(), todoDTO.getDescription(), todoDTO.getCompleted());
        return todoService.createTodo(task);
    }

    @PutMapping("/{id}")
    public Task updateTodo(@PathVariable Integer id, @Valid @RequestBody Task todoDTO) {
        Task updatedTask = new Task(todoDTO.getTitle(), todoDTO.getDescription(), todoDTO.getCompleted());
        updatedTask.setId(id); // ensure ID is set for update
        return todoService.updateTodo(id, updatedTask);
    }

    /*@PutMapping("/{id}")
    public Task updateTodo(@PathVariable Integer id, @Valid @RequestBody Task updatedTodo) {
        return todoService.updateTodo(id, updatedTodo);
    }*/

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Integer id) {
        todoService.deleteTodo(id);
    }
}
