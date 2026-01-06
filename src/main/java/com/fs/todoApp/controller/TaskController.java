package com.fs.todoApp.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController()
public class TaskController {
    
     private List<String> tasks = new ArrayList<>();
    @GetMapping("/")
    public String home() {
        return "Hello, Trunk based development!";
    }
    @PostMapping()
    Map addTask(@RequestParam String task){
        tasks.add(task);
        return Map.of("message", "Task added", "tasks", tasks);
    }
    
    
}
