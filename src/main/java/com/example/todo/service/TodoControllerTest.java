package com.example.todo.service;

import com.example.todo.Task;
import com.example.todo.Task;
import com.example.todo.TodoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TodoController.class)
class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TodoService todoService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetTodoById() throws Exception {
        Task task = new Task("Test Task", "Test Desc", false);
        task.setId(1);

        Mockito.when(todoService.getTodoById(1)).thenReturn(task);

        mockMvc.perform(get("/api/todos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Task"));
    }

    @Test
    void testCreateTodo() throws Exception {
        Task dto = new Task();
        dto.setTitle("New Task");
        dto.setDescription("Desc");
        dto.setCompleted(false);

        Task task = new Task(dto.getTitle(), dto.getDescription(), dto.getCompleted());
        task.setId(1);

        Mockito.when(todoService.createTodo(any(Task.class))).thenReturn(task);

        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("New Task"));
    }
}
