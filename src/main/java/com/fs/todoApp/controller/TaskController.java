package com.fs.todoApp.controller;

import org.springframework.web.bind.annotation.RestController;

import com.fs.todoApp.entity.Todo;
// import com.fs.todoApp.repository.TodoRepository;
import com.fs.todoApp.service.TodoService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;


@RequiredArgsConstructor
@RestController
public class TaskController {

    private final TodoService todoService;
    // private final TodoRepository todoRepository;

    @GetMapping("/")
    public String home() {
        return "Hello, Trunk based development!";
    }

    @PostMapping("/todos")
    public Todo addTask(@RequestBody Todo todo) {
        if (todo.getTitle() == null || todo.getTitle().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "title is required");
        }
        todo.setId(null); // avoid client-supplied IDs
        todo.setCompleted(todo.isCompleted());
        return todoService.saveTodo(todo);
    }

    @GetMapping("/todos")
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }
    // Bob feature: Mark completed
    @PatchMapping("/todos/{id}/complete")
    public Todo markTodoCompleted(@PathVariable Long id) {
        return todoService.markCompleted(id);
    }
     // Charlie feature: Delete todo
    @DeleteMapping("/delete/{id}")
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    } 
}
