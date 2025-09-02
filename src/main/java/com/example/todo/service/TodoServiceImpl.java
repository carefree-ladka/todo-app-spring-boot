package com.example.todo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.model.Todo;
import com.example.todo.model.User;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public List<Todo> getAll(User user) {
        return todoRepository.findAllByUser(user);
    }

    @Override
    public Todo create(Todo todo, User user) {
        todo.setUser(user);
        return todoRepository.save(todo);
    }

    @Override
    public Todo getById(Long id, User user) {
        return todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Override
    public Todo update(Long id, Todo todo, User user) {
        Todo existing = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new TodoNotFoundException(id));
        existing.setTitle(todo.getTitle());
        existing.setCompleted(todo.isCompleted());
        return todoRepository.save(existing);
    }

    @Override
    public void delete(Long id, User user) {
        Todo existing = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new TodoNotFoundException(id));
        todoRepository.delete(existing);
    }
}
