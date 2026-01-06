package com.fs.todoApp.service;

import org.springframework.stereotype.Service;

import com.fs.todoApp.entity.Todo;
import com.fs.todoApp.repository.TodoRepository;

import lombok.Data;
@Data
@Service
public class TodoService {

    private final TodoRepository todoRepository;
     // Alice feature: Create Todo
    public Todo saveTodo(Todo todo) {
        return todoRepository.save(todo);
    }
    
    
}
