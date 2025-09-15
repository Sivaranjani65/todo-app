package com.example.todo.service;

import com.example.todo.Task;
import com.example.todo.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TodoServiceImplTest {

    @Mock
    private UserRepository taskRepository;

    @InjectMocks
    private TodoServiceImpl todoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllTodos() {
        Task task1 = new Task("Task1", "Desc1", false);
        Task task2 = new Task("Task2", "Desc2", true);

        when(taskRepository.findAll(PageRequest.of(0, 5)))
                .thenReturn(new PageImpl<>(Arrays.asList(task1, task2)));

        Page<Task> result = todoService.getAllTodos(PageRequest.of(0, 5));

        assertEquals(2, result.getTotalElements());
        verify(taskRepository, times(1)).findAll(PageRequest.of(0, 5));
    }

    @Test
    void testGetTodoById_Found() {
        Task task = new Task("Test Task", "Test Desc", false);
        when(taskRepository.findById(1)).thenReturn(Optional.of(task));

        Task result = todoService.getTodoById(1);

        assertEquals("Test Task", result.getTitle());
        verify(taskRepository, times(1)).findById(1);
    }

    @Test
    void testGetTodoById_NotFound() {
        when(taskRepository.findById(99)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> todoService.getTodoById(99));

        assertEquals("Todo not found with id 99", exception.getMessage());
    }

    @Test
    void testCreateTodo() {
        Task task = new Task("New Task", "New Desc", false);
        when(taskRepository.save(task)).thenReturn(task);

        Task result = todoService.createTodo(task);

        assertEquals("New Task", result.getTitle());
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void testUpdateTodo() {
        Task existingTask = new Task("Old Title", "Old Desc", false);
        existingTask.setId(1);

        Task updatedTask = new Task("New Title", "New Desc", true);

        when(taskRepository.findById(1)).thenReturn(Optional.of(existingTask));
        when(taskRepository.save(any(Task.class))).thenReturn(updatedTask);

        Task result = todoService.updateTodo(1, updatedTask);

        assertEquals("New Title", result.getTitle());
        assertTrue(result.getCompleted());
    }

    @Test
    void testDeleteTodo() {
        Task task = new Task("Delete Me", "Desc", false);
        task.setId(1);

        when(taskRepository.findById(1)).thenReturn(Optional.of(task));

        todoService.deleteTodo(1);

        verify(taskRepository, times(1)).delete(task);
    }
}
