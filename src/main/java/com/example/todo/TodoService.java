package com.example.todo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TodoService {
    List<Task> getAllTodos();
    Page<Task> getAllTodos(Pageable pageable);  // <-- Add this
    Task getTodoById(Integer id);
    Task createTodo(Task task);
    Task updateTodo(Integer id, Task updatedTask);
    void deleteTodo(Integer id);
}

