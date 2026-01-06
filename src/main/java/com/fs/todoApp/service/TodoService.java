package com.fs.todoApp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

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
       return todoRepository.findAll().stream().toList();
    }
     // Bob feature: Mark Todo Completed
    public Todo markCompleted(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found"));
        todo.setCompleted(true);
        return todoRepository.save(todo);
    }  
    // Charlie feature: Delete Todo
    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }
}
