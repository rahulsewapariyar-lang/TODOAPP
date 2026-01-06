package com.fs.todoApp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.fs.todoApp.entity.Todo;
import com.fs.todoApp.service.TodoService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RequiredArgsConstructor
@RestController
public class TaskController {

    private final TodoService todoService;

    @GetMapping("/")
    public String home() {
        return "Hello, Trunk based development!";
    }

    @PostMapping("/todos")
    public Todo addTask(@RequestParam String title) {
        Todo todo = new Todo(title);
        return todoService.saveTodo(todo);
    }

    @GetMapping("/todos")
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }
}
