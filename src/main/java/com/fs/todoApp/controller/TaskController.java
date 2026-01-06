package com.fs.todoApp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.fs.todoApp.entity.Todo;
import com.fs.todoApp.service.TodoService;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController()
@Data
public class TaskController {
    
    private List<String> tasks = new ArrayList<>();
    private TodoService  todoService;
    @GetMapping("/")
    public String home() {
        return "Hello, Trunk based development!";
    }
    // Alice feature: Create Todo
    @PostMapping
    public Todo createTodo(@RequestBody Todo todo) {
        return todoService.saveTodo(todo);
    }
    
}
