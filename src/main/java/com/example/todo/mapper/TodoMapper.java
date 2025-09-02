package com.example.todo.mapper;

import org.springframework.stereotype.Component;

import com.example.todo.dto.CreateTodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.dto.UpdateTodoRequest;
import com.example.todo.model.Todo;

@Component
public class TodoMapper {

    // Convert CreateTodoRequest DTO → Todo entity
    public Todo toEntity(CreateTodoRequest request) {
        return new Todo(null, request.getTitle(), request.isCompleted());
    }

    // Convert UpdateTodoRequest DTO → Todo entity
    public Todo toEntity(UpdateTodoRequest request, Long id) {
        return new Todo(id, request.getTitle(), request.isCompleted());
    }

    // Convert Todo entity → TodoResponse DTO
    public TodoResponse toResponse(Todo todo) {
        return new TodoResponse(todo.getId(), todo.getTitle(), todo.isCompleted());
    }
}
