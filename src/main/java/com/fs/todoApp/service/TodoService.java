package com.fs.todoApp.service;

@service
public class TodoService {

     // Alice feature: Create Todo
    public Todo saveTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    
}
