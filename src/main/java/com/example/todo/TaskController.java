package com.example.todo;

import org.springframework.web.bind.annotation.*;
//import com.example.todo;
import com.example.todo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    //while using database
    @Autowired
    private UserRepository todoRepository;

    @GetMapping
    public List<Task> getAllTodos() {
        return todoRepository.findAll();
    }

    @GetMapping("/completed")
    public List<Task> getCompletedTodos() {
        return todoRepository.findByCompleted(true);
    }

    @GetMapping("/pending")
    public List<Task> getPendingTodos() {
        return todoRepository.findByCompleted(false);
    }

    // Add a new todo
    @PostMapping
    public Task createTodo(@RequestBody Task todo) {
        return todoRepository.save(todo);
    }

    // ✅ Get Todo by ID
    @GetMapping("/{id}")
    public Task getTodoById(@PathVariable Integer id) {
        return todoRepository.findById(id).orElse(null);
    }

    // ✅ Update Todo
    @PutMapping("/{id}")
    public Task updateTodo(@PathVariable Integer id, @RequestBody Task newTodo) {
        return todoRepository.findById(id).map(todo -> {
            todo.setTitle(newTodo.getTitle());
            todo.setDescription(newTodo.getDescription());
            todo.setCompleted(newTodo.getCompleted());
            return todoRepository.save(todo);
        }).orElse(null);
    }

    // ✅ Delete Todo
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable Integer id) {
        todoRepository.deleteById(id);
        return "Deleted Successfully!";
    }
/*
    private List<Task> tasks = new ArrayList<>();
    private int idCounter = 1;

    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        task.setId(idCounter++);
        tasks.add(task);
        return task;
    }
    @PostMapping
    public Task addTask(@RequestBody Task task) {
        // Only if ID is 0 (not set), auto-assign
        if (task.getId() == 0) {
            task.setId(idCounter++);
        }
        tasks.add(task);
        return task;
    }


    @PutMapping("/{id}")
    public Task updateTask(@PathVariable int id, @RequestBody Task updatedTask) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(updatedTask.getTitle());
                task.setCompleted(updatedTask.isCompleted());
                return task;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id) {
        tasks.removeIf(task -> task.getId() == id);
        return "Task deleted.";
    }*/
}
