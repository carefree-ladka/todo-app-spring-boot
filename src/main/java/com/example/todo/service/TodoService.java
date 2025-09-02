package com.example.todo.service;

import java.util.List;

import com.example.todo.model.Todo;
import com.example.todo.model.User;

public interface TodoService {
    List<Todo> getAll(User user);

    Todo getById(Long id, User user);

    Todo create(Todo todo, User user);

    Todo update(Long id, Todo todo, User user);

    void delete(Long id, User user);
}
