package com.example.todo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.dto.CreateTodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.dto.UpdateTodoRequest;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.model.Todo;
import com.example.todo.model.User;
import com.example.todo.service.TodoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;
    private final TodoMapper mapper;

    public TodoController(TodoService todoService, TodoMapper mapper) {
        this.todoService = todoService;
        this.mapper = mapper;
    }

    // GET all todos for the logged-in user
    @GetMapping
    public List<TodoResponse> getAllTodos(@AuthenticationPrincipal User user) {
        return todoService.getAll(user).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    // GET a single todo by ID for the logged-in user
    @GetMapping("/{id}")
    public TodoResponse getTodoById(@PathVariable Long id, @AuthenticationPrincipal User user) {
        Todo todo = todoService.getById(id, user);
        return mapper.toResponse(todo);
    }

    // CREATE a new todo for the logged-in user
    @PostMapping
    public TodoResponse createTodo(@Valid @RequestBody CreateTodoRequest request,
            @AuthenticationPrincipal User user) {
        Todo todo = todoService.create(mapper.toEntity(request), user);
        return mapper.toResponse(todo);
    }

    // UPDATE a todo for the logged-in user
    @PutMapping("/{id}")
    public TodoResponse updateTodo(@PathVariable Long id,
            @Valid @RequestBody UpdateTodoRequest request,
            @AuthenticationPrincipal User user) {
        Todo updated = todoService.update(id, mapper.toEntity(request, id), user);
        return mapper.toResponse(updated);
    }

    // DELETE a todo for the logged-in user
    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id, @AuthenticationPrincipal User user) {
        todoService.delete(id, user);
    }
}
