package com.example.todo.service;

import java.util.List;

import com.example.todo.model.Todo;

public interface TodoService {
    List<Todo> getAll();

    Todo getById(Long id);

    Todo create(Todo todo);

    Todo update(Long id, Todo todo);

    void delete(Long id);
}
