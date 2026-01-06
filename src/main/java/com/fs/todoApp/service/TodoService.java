package com.fs.todoApp.service;

import java.util.List;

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
    public List<Todo> getAllTodos() {
        // TODO Auto-generated method stub
       return todoRepository.findAll();
    }
    
    
    
}
