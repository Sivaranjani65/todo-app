package com.example.todo.service;

import com.example.todo.Task;
import com.example.todo.TodoService;
import com.example.todo.UserRepository;

import com.example.todo.exception.TodoNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;

@Service
public class TodoServiceImpl implements TodoService {

    private final UserRepository todoRepository;

    public TodoServiceImpl(UserRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Get all todos
    //@Override
    public List<Task> getAllTodos() {
        return todoRepository.findAll();
    }

    @Override
    public Page<Task> getAllTodos(Pageable pageable) {
        return todoRepository.findAll(pageable);
    }

    // Create new todo
    public Task createTodo(Task todo) {
        return todoRepository.save(todo);
    }

    // Update todo
    public Task updateTodo(Integer id, Task updatedTodo) {
        return todoRepository.findById(id)
                .map(todo -> {
                    todo.setTitle(updatedTodo.getTitle());
                    todo.setDescription(updatedTodo.getDescription());
                    todo.setCompleted(updatedTodo.getCompleted());
                    return todoRepository.save(todo);
                })
                .orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
    }

    // Delete todo
    public void deleteTodo(Integer id) {
        todoRepository.deleteById(id);
    }

    private static final Logger logger = LoggerFactory.getLogger(TodoServiceImpl.class);

    // Get todo by ID
    //public Optional<Task> getTodoById(Integer id) {
    //return todoRepository.findById(id);
    // }

    // Example: logging inside a method
    public Task getTodoById(Integer id) {
        logger.info("Fetching todo with id: {}", id);  // normal info log
        return todoRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Todo not found with id: {}", id); // error log
                    return new TodoNotFoundException(id);
                    //return new RuntimeException("Todo not found with id " + id);
                });
    }
}
